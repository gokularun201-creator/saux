package com.wangzan101.mika.teach;

import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.google.mlkit.common.MlKitException;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.core.assembly.TaskToolsKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.learn.knowledge.FrontMatter;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.GuideInfo;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.core.learn.skills.PersonalSkills;
import com.wangzan101.mika.core.learn.teach.RouteStep;
import com.wangzan101.mika.core.learn.teach.TeachDraft;
import com.wangzan101.mika.core.learn.teach.TeachKt;
import com.wangzan101.mika.core.learn.teach.TeachObservation;
import com.wangzan101.mika.core.learn.teach.TeachPhase;
import com.wangzan101.mika.core.learn.teach.TeachPublish;
import com.wangzan101.mika.core.learn.teach.TeachRecovery;
import com.wangzan101.mika.core.learn.teach.TeachRoute;
import com.wangzan101.mika.core.learn.teach.TeachSession;
import com.wangzan101.mika.core.learn.teach.TeachSkill;
import com.wangzan101.mika.core.learn.teach.TeachSummary;
import com.wangzan101.mika.core.learn.teach.TeachTrace;
import com.wangzan101.mika.core.learn.teach.TeachWatch;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.settings.ProviderModelFactoryKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.task.TaskCenterState;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.MainActivity;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TeachRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\u0019J\u0006\u0010$\u001a\u00020\u0019J\u000e\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020'J\u0010\u0010(\u001a\u00020\"2\b\u0010)\u001a\u0004\u0018\u00010\u0017J\u0010\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020\u0017J\u0006\u0010-\u001a\u00020\"J\b\u0010.\u001a\u0004\u0018\u00010+J\u0006\u0010/\u001a\u00020\"J\u0006\u00100\u001a\u00020\"J\b\u00101\u001a\u0004\u0018\u00010+J\u0006\u00102\u001a\u00020\"J\u000e\u00103\u001a\u00020\"2\u0006\u00104\u001a\u00020\u0014J\u0016\u00105\u001a\u00020\"2\u0006\u00106\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u00107J\u0010\u00108\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u0010H\u0002J(\u00109\u001a\u00020\"2\u0006\u00106\u001a\u00020\u00102\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00172\u0006\u0010=\u001a\u00020>H\u0002J(\u0010?\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u00102\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00172\u0006\u0010=\u001a\u00020>H\u0002J(\u0010@\u001a\u00020\"2\u0006\u0010A\u001a\u00020\u00102\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00172\u0006\u0010=\u001a\u00020>H\u0002J\u0010\u0010B\u001a\u00020\"2\u0006\u00106\u001a\u00020\u0010H\u0002J\u0016\u0010C\u001a\u00020\"2\u0006\u00106\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u00107J\u0018\u0010D\u001a\u00020\"2\u0006\u00106\u001a\u00020\u00102\u0006\u0010E\u001a\u00020+H\u0002J*\u0010F\u001a\u0004\u0018\u00010>2\u0006\u00106\u001a\u00020\u00102\u0006\u0010:\u001a\u00020;2\b\u0010G\u001a\u0004\u0018\u00010HH\u0082@¢\u0006\u0002\u0010IJ\u0010\u0010J\u001a\u00020;2\u0006\u00106\u001a\u00020\u0010H\u0002J\n\u0010K\u001a\u0004\u0018\u00010HH\u0002J\b\u0010L\u001a\u00020MH\u0002J\b\u0010N\u001a\u00020\"H\u0002J\b\u0010O\u001a\u00020\"H\u0002J\b\u0010P\u001a\u00020\"H\u0002J\u0018\u0010Q\u001a\u00020\"2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020SH\u0002J\b\u0010U\u001a\u00020\u0019H\u0002J\u0012\u0010V\u001a\u00020\"2\b\u0010E\u001a\u0004\u0018\u00010+H\u0002J\u0010\u0010W\u001a\u00020+2\u0006\u0010E\u001a\u00020+H\u0002J\b\u0010X\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006Y"}, d2 = {"Lcom/wangzan101/mika/teach/TeachRuntime;", "", KnowledgeIndex.APP, "Landroid/content/Context;", "tasks", "Lcom/wangzan101/mika/task/TaskCenterState;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/task/TaskCenterState;)V", "files", "Lcom/wangzan101/mika/teach/TeachFiles;", "chip", "Lcom/wangzan101/mika/teach/TeachChip;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "lock", "session", "Lcom/wangzan101/mika/core/learn/teach/TeachSession;", "work", "Lkotlinx/coroutines/Job;", "draft", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "folded", "", "", "basic", "", "_ui", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/teach/TeachUi;", "ui", "Lkotlinx/coroutines/flow/StateFlow;", "getUi", "()Lkotlinx/coroutines/flow/StateFlow;", "recover", "", "wantsEvents", "blocksTasks", "offer", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/core/learn/teach/TeachObservation;", "prefill", "text", RootControl.KEY_START, "Lcom/wangzan101/mika/teach/TeachNotice;", TaskService.EXTRA_GOAL, "pause", "resume", "end", "retry", "accept", "discard", "forget", KnowledgeIndex.SKILL, "summarize", "snapshot", "(Lcom/wangzan101/mika/core/learn/teach/TeachSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCurrent", "adoptDraft", "route", "Lcom/wangzan101/mika/core/learn/teach/TeachRoute;", "draftId", "result", "Lcom/wangzan101/mika/core/learn/teach/TeachDraft$Result;", "commitDraft", "applyDraft", "cur", "launchWork", "restoreDraft", "failDraft", HistoryRead.NOTICE, "build", "chosen", "Lcom/wangzan101/mika/core/model/ChatModel;", "(Lcom/wangzan101/mika/core/learn/teach/TeachSession;Lcom/wangzan101/mika/core/learn/teach/TeachRoute;Lcom/wangzan101/mika/core/model/ChatModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foldRoute", ProviderStore.USE_MODEL, "skills", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;", "interrupt", "loseWatch", "openReview", "setPhase", HelperHandoff.KEY_NEXT, "Lcom/wangzan101/mika/core/learn/teach/TeachPhase;", MainScreenWatch.KEY_FROM, "busy", "publish", "fail", "newId", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachRuntime {
    public static final int $stable = 8;
    private final MutableStateFlow<TeachUi> _ui;
    private final Context app;
    private boolean basic;
    private final TeachChip chip;
    private PersonalSkill draft;
    private final TeachFiles files;
    private List<String> folded;
    private final Object lock;
    private final CoroutineScope scope;
    private TeachSession session;
    private final TaskCenterState tasks;
    private final StateFlow<TeachUi> ui;
    private Job work;

    /* JADX INFO: compiled from: TeachRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TeachPhase.values().length];
            try {
                iArr[TeachPhase.Drafting.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TeachPhase.Reviewing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.teach.TeachRuntime$restoreDraft$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TeachRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.teach.TeachRuntime", f = "TeachRuntime.kt", i = {0, 1, 1, 2, 2, 2}, l = {349, 363, 369}, m = "restoreDraft", n = {"snapshot", "snapshot", "found", "snapshot", "found", "routeFolded"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C17811 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C17811(Continuation<? super C17811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TeachRuntime.this.restoreDraft(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.teach.TeachRuntime$summarize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TeachRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.teach.TeachRuntime", f = "TeachRuntime.kt", i = {0, 1, 1, 2}, l = {264, 274, 279}, m = "summarize", n = {"snapshot", "snapshot", "route", "snapshot"}, s = {"L$0", "L$0", "L$1", "L$0"})
    static final class C17821 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17821(Continuation<? super C17821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TeachRuntime.this.summarize(null, this);
        }
    }

    public TeachRuntime(Context app, TaskCenterState tasks) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.app = app;
        this.tasks = tasks;
        File filesDir = app.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        this.files = new TeachFiles(filesDir);
        this.chip = new TeachChip(new Function0() { // from class: com.wangzan101.mika.teach.TeachRuntime$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TeachRuntime.chip$lambda$0(this.f$0);
            }
        }, new Function0() { // from class: com.wangzan101.mika.teach.TeachRuntime$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TeachRuntime.chip$lambda$1(this.f$0);
            }
        }, new Function0() { // from class: com.wangzan101.mika.teach.TeachRuntime$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TeachRuntime.chip$lambda$2(this.f$0);
            }
        });
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        this.scope = CoroutineScope;
        this.lock = new Object();
        this.folded = CollectionsKt.emptyList();
        MutableStateFlow<TeachUi> MutableStateFlow = StateFlowKt.MutableStateFlow(new TeachUi(null, null, null, null, null, false, null, 127, null));
        this._ui = MutableStateFlow;
        this.ui = FlowKt.asStateFlow(MutableStateFlow);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit chip$lambda$0(TeachRuntime teachRuntime) {
        teachRuntime.pause();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit chip$lambda$1(TeachRuntime teachRuntime) {
        teachRuntime.resume();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit chip$lambda$2(TeachRuntime teachRuntime) {
        teachRuntime.end();
        teachRuntime.openReview();
        return Unit.INSTANCE;
    }

    public final StateFlow<TeachUi> getUi() {
        return this.ui;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.teach.TeachRuntime$1, reason: invalid class name */
    /* JADX INFO: compiled from: TeachRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.teach.TeachRuntime$1", f = "TeachRuntime.kt", i = {}, l = {SkinSpec.DEFAULT_SCRIM}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TeachRuntime.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<ScreenAccessibility> companion = ScreenAccessibility.INSTANCE.getInstance();
                final TeachRuntime teachRuntime = TeachRuntime.this;
                this.label = 1;
                if (companion.collect(new FlowCollector() { // from class: com.wangzan101.mika.teach.TeachRuntime.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((ScreenAccessibility) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(ScreenAccessibility screenAccessibility, Continuation<? super Unit> continuation) {
                        if (screenAccessibility == null) {
                            teachRuntime.interrupt();
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void recover() {
        TeachSession teachSessionLoad = this.files.load();
        if (teachSessionLoad == null) {
            return;
        }
        TeachSession teachSessionAfterLoad = TeachRecovery.INSTANCE.afterLoad(teachSessionLoad);
        synchronized (this.lock) {
            this.session = teachSessionAfterLoad;
            if (!Intrinsics.areEqual(teachSessionAfterLoad, teachSessionLoad)) {
                this.files.save(teachSessionAfterLoad);
            }
        }
        int i = WhenMappings.$EnumSwitchMapping$0[teachSessionAfterLoad.getPhase().ordinal()];
        if (i == 1) {
            publish(null);
            launchWork(teachSessionAfterLoad);
        } else if (i == 2) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17801(teachSessionAfterLoad, null), 3, null);
        } else {
            publish(null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.teach.TeachRuntime$recover$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TeachRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.teach.TeachRuntime$recover$1", f = "TeachRuntime.kt", i = {}, l = {MlKitException.NOT_ENOUGH_SPACE}, m = "invokeSuspend", n = {}, s = {})
    static final class C17801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TeachSession $snapshot;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17801(TeachSession teachSession, Continuation<? super C17801> continuation) {
            super(2, continuation);
            this.$snapshot = teachSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TeachRuntime.this.new C17801(this.$snapshot, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (TeachRuntime.this.restoreDraft(this.$snapshot, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final boolean wantsEvents() {
        boolean z;
        TeachPhase phase;
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            z = false;
            if (teachSession != null && (phase = teachSession.getPhase()) != null && phase.collects()) {
                z = true;
            }
        }
        return z;
    }

    public final boolean blocksTasks() {
        boolean z;
        TeachPhase phase;
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            z = false;
            if (teachSession != null && (phase = teachSession.getPhase()) != null && phase.blocksTasks()) {
                z = true;
            }
        }
        return z;
    }

    public final void offer(TeachObservation event) {
        Intrinsics.checkNotNullParameter(event, "event");
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            if (teachSession == null) {
                return;
            }
            TeachTrace teachTrace = TeachTrace.INSTANCE;
            String packageName = this.app.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            TeachSession teachSessionReduce = teachTrace.reduce(teachSession, event, packageName);
            if (teachSessionReduce == teachSession) {
                return;
            }
            boolean z = (teachSessionReduce.getSteps().size() == teachSession.getSteps().size() && teachSessionReduce.getPhase() == teachSession.getPhase() && teachSessionReduce.getTruncated() == teachSession.getTruncated()) ? false : true;
            this.session = teachSessionReduce;
            publish(null);
            if (!z) {
                teachSessionReduce = null;
            }
            if (teachSessionReduce != null) {
                this.files.save(teachSessionReduce);
            }
        }
    }

    public final void prefill(String text) {
        String string;
        String str = (text == null || (string = StringsKt.trim((CharSequence) text).toString()) == null || !TeachKt.teachGoalAccepted(string)) ? null : string;
        MutableStateFlow<TeachUi> mutableStateFlow = this._ui;
        mutableStateFlow.setValue(TeachUi.copy$default(mutableStateFlow.getValue(), null, null, str, null, null, false, null, 123, null));
    }

    public final TeachNotice start(String goal) {
        CapsuleController capsule;
        Intrinsics.checkNotNullParameter(goal, "goal");
        String string = StringsKt.trim((CharSequence) goal).toString();
        if (string.length() == 0) {
            return fail(TeachNotice.NeedGoal);
        }
        if (!TeachKt.teachGoalAccepted(string)) {
            return fail(TeachNotice.SecretGoal);
        }
        if (busy()) {
            return fail(TeachNotice.Busy);
        }
        if (ScreenAccessibility.INSTANCE.getInstance().getValue() == null) {
            return fail(TeachNotice.NoAccessibility);
        }
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            if (teachSession != null && teachSession.getPhase() != TeachPhase.Saved && teachSession.getPhase() != TeachPhase.Idle) {
                return null;
            }
            Unit unit = Unit.INSTANCE;
            Job job = this.work;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            if (!this.chip.show(TeachPhase.Recording)) {
                return fail(TeachNotice.NoVisibleStop);
            }
            synchronized (this.lock) {
                this.session = new TeachSession(newId(), string, TeachPhase.Recording, (List) null, false, (String) null, System.currentTimeMillis(), (String) null, (Boolean) null, 440, (DefaultConstructorMarker) null);
                this.draft = null;
                this.folded = CollectionsKt.emptyList();
                this.basic = false;
                TeachFiles teachFiles = this.files;
                TeachSession teachSession2 = this.session;
                Intrinsics.checkNotNull(teachSession2);
                teachFiles.save(teachSession2);
                publish(null);
                Unit unit2 = Unit.INSTANCE;
            }
            MutableStateFlow<TeachUi> mutableStateFlow = this._ui;
            mutableStateFlow.setValue(TeachUi.copy$default(mutableStateFlow.getValue(), null, null, null, null, null, false, null, 123, null));
            TeachNotifier.INSTANCE.tryShow(this.app, TeachPhase.Recording);
            Context applicationContext = this.app.getApplicationContext();
            MikaApp mikaApp = applicationContext instanceof MikaApp ? (MikaApp) applicationContext : null;
            if (mikaApp == null || (capsule = mikaApp.getCapsule()) == null) {
                return null;
            }
            capsule.yieldToTeaching();
            return null;
        }
    }

    public final void pause() {
        TeachPhase phase;
        setPhase(TeachPhase.Paused, TeachPhase.Recording);
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            phase = teachSession != null ? teachSession.getPhase() : null;
        }
        if (phase != TeachPhase.Paused || this.chip.show(TeachPhase.Paused)) {
            return;
        }
        loseWatch();
    }

    public final TeachNotice resume() {
        if (busy()) {
            return fail(TeachNotice.Busy);
        }
        if (ScreenAccessibility.INSTANCE.getInstance().getValue() == null) {
            return fail(TeachNotice.NoAccessibility);
        }
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            if (teachSession == null) {
                return TeachNotice.NeedGoal;
            }
            if (teachSession.getPhase() != TeachPhase.Paused && teachSession.getPhase() != TeachPhase.Interrupted) {
                return null;
            }
            Unit unit = Unit.INSTANCE;
            if (!TeachWatch.INSTANCE.allowsCollecting(this.chip.show(TeachPhase.Recording))) {
                return fail(TeachNotice.NoVisibleStop);
            }
            synchronized (this.lock) {
                TeachSession teachSession2 = this.session;
                if (teachSession2 != null && (teachSession2.getPhase() == TeachPhase.Paused || teachSession2.getPhase() == TeachPhase.Interrupted)) {
                    TeachSession teachSessionCopy = teachSession2.copy((507 & 1) != 0 ? teachSession2.id : null, (507 & 2) != 0 ? teachSession2.goal : null, (507 & 4) != 0 ? teachSession2.phase : TeachPhase.Recording, (507 & 8) != 0 ? teachSession2.steps : null, (507 & 16) != 0 ? teachSession2.truncated : false, (507 & 32) != 0 ? teachSession2.draftId : null, (507 & 64) != 0 ? teachSession2.updatedAt : System.currentTimeMillis(), (507 & 128) != 0 ? teachSession2.acceptedName : null, (507 & 256) != 0 ? teachSession2.byModel : null);
                    this.session = teachSessionCopy;
                    TeachFiles teachFiles = this.files;
                    Intrinsics.checkNotNull(teachSessionCopy);
                    teachFiles.save(teachSessionCopy);
                    publish(null);
                    Unit unit2 = Unit.INSTANCE;
                    TeachNotifier.INSTANCE.tryShow(this.app, TeachPhase.Recording);
                    return null;
                }
                this.chip.hide();
                return teachSession2 == null ? TeachNotice.NeedGoal : null;
            }
        }
    }

    public final void end() {
        this.chip.hide();
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            if (teachSession == null) {
                return;
            }
            if (teachSession.getPhase() == TeachPhase.Recording || teachSession.getPhase() == TeachPhase.Paused || teachSession.getPhase() == TeachPhase.Interrupted) {
                TeachSession teachSessionCopy = teachSession.copy((507 & 1) != 0 ? teachSession.id : null, (507 & 2) != 0 ? teachSession.goal : null, (507 & 4) != 0 ? teachSession.phase : TeachPhase.Drafting, (507 & 8) != 0 ? teachSession.steps : null, (507 & 16) != 0 ? teachSession.truncated : false, (507 & 32) != 0 ? teachSession.draftId : null, (507 & 64) != 0 ? teachSession.updatedAt : System.currentTimeMillis(), (507 & 128) != 0 ? teachSession.acceptedName : null, (507 & 256) != 0 ? teachSession.byModel : null);
                this.session = teachSessionCopy;
                this.files.save(teachSessionCopy);
                publish(null);
                TeachNotifier.INSTANCE.cancel(this.app);
                launchWork(teachSessionCopy);
            }
        }
    }

    public final void retry() {
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            if (teachSession == null) {
                return;
            }
            if (teachSession.getPhase() == TeachPhase.Reviewing && teachSession.getDraftId() == null) {
                TeachSession teachSessionCopy = teachSession.copy((507 & 1) != 0 ? teachSession.id : null, (507 & 2) != 0 ? teachSession.goal : null, (507 & 4) != 0 ? teachSession.phase : TeachPhase.Drafting, (507 & 8) != 0 ? teachSession.steps : null, (507 & 16) != 0 ? teachSession.truncated : false, (507 & 32) != 0 ? teachSession.draftId : null, (507 & 64) != 0 ? teachSession.updatedAt : System.currentTimeMillis(), (507 & 128) != 0 ? teachSession.acceptedName : null, (507 & 256) != 0 ? teachSession.byModel : null);
                this.session = teachSessionCopy;
                this.files.save(teachSessionCopy);
                publish(null);
                launchWork(teachSessionCopy);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    public final TeachNotice accept() {
        TeachSession teachSession;
        Object objM9749constructorimpl;
        synchronized (this.lock) {
            teachSession = this.session;
        }
        if (teachSession == null) {
            return null;
        }
        String draftId = teachSession.getDraftId();
        if (draftId == null) {
            return fail(TeachNotice.DraftFailed);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            TeachRuntime teachRuntime = this;
            objM9749constructorimpl = Result.m9749constructorimpl(PersonalSkills.DefaultImpls.approve$default(skills(), draftId, null, 2, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        PersonalSkill personalSkill = (PersonalSkill) objM9749constructorimpl;
        if (personalSkill == null) {
            return fail(TeachNotice.DraftFailed);
        }
        Object obj = FrontMatter.INSTANCE.parse(personalSkill.getMarkdown()).getFirst().get("display");
        String name = obj instanceof String ? (String) obj : null;
        if (name == null) {
            name = personalSkill.getName();
        } else {
            if (StringsKt.isBlank(name)) {
                name = null;
            }
            if (name == null) {
                name = personalSkill.getName();
            }
        }
        String str = name;
        synchronized (this.lock) {
            TeachSession teachSession2 = this.session;
            if (!Intrinsics.areEqual(teachSession2 != null ? teachSession2.getId() : null, teachSession.getId())) {
                return null;
            }
            TeachSession teachSessionCopy = teachSession2.copy((507 & 1) != 0 ? teachSession2.id : null, (507 & 2) != 0 ? teachSession2.goal : null, (507 & 4) != 0 ? teachSession2.phase : TeachPhase.Saved, (507 & 8) != 0 ? teachSession2.steps : null, (507 & 16) != 0 ? teachSession2.truncated : false, (507 & 32) != 0 ? teachSession2.draftId : null, (507 & 64) != 0 ? teachSession2.updatedAt : System.currentTimeMillis(), (507 & 128) != 0 ? teachSession2.acceptedName : str, (507 & 256) != 0 ? teachSession2.byModel : null);
            this.session = teachSessionCopy;
            TeachFiles teachFiles = this.files;
            Intrinsics.checkNotNull(teachSessionCopy);
            teachFiles.save(teachSessionCopy);
            publish(null);
            Unit unit = Unit.INSTANCE;
            return null;
        }
    }

    public final void discard() {
        String draftId;
        this.chip.hide();
        Job job = this.work;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            draftId = teachSession != null ? teachSession.getDraftId() : null;
            this.session = null;
            this.draft = null;
            this.folded = CollectionsKt.emptyList();
            this.basic = false;
            this.files.delete();
            publish(null);
        }
        TeachNotifier.INSTANCE.cancel(this.app);
        if (draftId != null) {
            skills().reject(draftId);
        }
    }

    public final void forget(PersonalSkill skill) {
        String id;
        Intrinsics.checkNotNullParameter(skill, "skill");
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            if (teachSession == null || (id = teachSession.getId()) == null) {
                TeachSession teachSessionLoad = this.files.load();
                id = teachSessionLoad != null ? teachSessionLoad.getId() : null;
            }
        }
        if (id != null && TeachSkill.INSTANCE.retiresTrace(skill, id)) {
            this.chip.hide();
            synchronized (this.lock) {
                TeachSession teachSession2 = this.session;
                if (Intrinsics.areEqual(teachSession2 != null ? teachSession2.getId() : null, id)) {
                    this.session = null;
                    this.draft = null;
                    this.folded = CollectionsKt.emptyList();
                    this.basic = false;
                    publish(null);
                }
                TeachSession teachSessionLoad2 = this.files.load();
                if (Intrinsics.areEqual(teachSessionLoad2 != null ? teachSessionLoad2.getId() : null, id)) {
                    this.files.delete();
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:48:0x0103 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object summarize(TeachSession teachSession, Continuation<? super Unit> continuation) {
        C17821 c17821;
        TeachRoute teachRoute;
        Object objWithContext;
        Pair pair;
        Boolean byModel;
        boolean zBooleanValue;
        if (continuation instanceof C17821) {
            c17821 = (C17821) continuation;
            if ((c17821.label & Integer.MIN_VALUE) != 0) {
                c17821.label -= Integer.MIN_VALUE;
            } else {
                c17821 = new C17821(continuation);
            }
        } else {
            c17821 = new C17821(continuation);
        }
        Object objWithContext2 = c17821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17821.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext2);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            TeachRuntime$summarize$route$1 teachRuntime$summarize$route$1 = new TeachRuntime$summarize$route$1(this, teachSession, null);
            c17821.L$0 = teachSession;
            c17821.label = 1;
            objWithContext2 = BuildersKt.withContext(io2, teachRuntime$summarize$route$1, c17821);
            if (objWithContext2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                teachSession = (TeachSession) c17821.L$0;
                ResultKt.throwOnFailure(objWithContext2);
            } else if (i == 2) {
                TeachRoute teachRoute2 = (TeachRoute) c17821.L$1;
                TeachSession teachSession2 = (TeachSession) c17821.L$0;
                ResultKt.throwOnFailure(objWithContext2);
                teachRoute = teachRoute2;
                teachSession = teachSession2;
                objWithContext = objWithContext2;
                pair = (Pair) objWithContext;
                if (pair != null) {
                    String str = (String) pair.getFirst();
                    PersonalSkill personalSkill = (PersonalSkill) pair.getSecond();
                    byModel = teachSession.getByModel();
                    if (byModel != null) {
                        zBooleanValue = byModel.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    adoptDraft(teachSession, teachRoute, str, new TeachDraft.Result(personalSkill, zBooleanValue));
                    return Unit.INSTANCE;
                }
                CoroutineDispatcher io3 = Dispatchers.getIO();
                TeachRuntime$summarize$outcome$1 teachRuntime$summarize$outcome$1 = new TeachRuntime$summarize$outcome$1(this, teachSession, teachRoute, null);
                c17821.L$0 = teachSession;
                c17821.L$1 = null;
                c17821.label = 3;
                objWithContext2 = BuildersKt.withContext(io3, teachRuntime$summarize$outcome$1, c17821);
                if (objWithContext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                teachSession = (TeachSession) c17821.L$0;
                ResultKt.throwOnFailure(objWithContext2);
            }
            if (Intrinsics.areEqual((TeachSummary.Outcome) objWithContext2, TeachSummary.Outcome.Failed.INSTANCE)) {
                failDraft(teachSession, TeachNotice.DraftFailed);
            }
            return Unit.INSTANCE;
        }
        teachRoute = (TeachRoute) objWithContext2;
        if (teachRoute == null) {
            failDraft(teachSession, TeachNotice.DraftFailed);
            return Unit.INSTANCE;
        }
        List<RouteStep> steps = teachRoute.getSteps();
        if (!(steps instanceof Collection) || !steps.isEmpty()) {
            Iterator<T> it = steps.iterator();
            do {
                if (it.hasNext()) {
                }
            } while (((RouteStep) it.next()).getKind() == null);
            CoroutineDispatcher io4 = Dispatchers.getIO();
            TeachRuntime$summarize$existing$1 teachRuntime$summarize$existing$1 = new TeachRuntime$summarize$existing$1(this, teachSession, null);
            c17821.L$0 = teachSession;
            c17821.L$1 = teachRoute;
            c17821.label = 2;
            objWithContext = BuildersKt.withContext(io4, teachRuntime$summarize$existing$1, c17821);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            pair = (Pair) objWithContext;
            if (pair != null) {
                String str2 = (String) pair.getFirst();
                PersonalSkill personalSkill2 = (PersonalSkill) pair.getSecond();
                byModel = teachSession.getByModel();
                if (byModel != null) {
                    zBooleanValue = byModel.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                adoptDraft(teachSession, teachRoute, str2, new TeachDraft.Result(personalSkill2, zBooleanValue));
                return Unit.INSTANCE;
            }
            CoroutineDispatcher io5 = Dispatchers.getIO();
            TeachRuntime$summarize$outcome$1 teachRuntime$summarize$outcome$2 = new TeachRuntime$summarize$outcome$1(this, teachSession, teachRoute, null);
            c17821.L$0 = teachSession;
            c17821.L$1 = null;
            c17821.label = 3;
            objWithContext2 = BuildersKt.withContext(io5, teachRuntime$summarize$outcome$2, c17821);
            if (objWithContext2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (Intrinsics.areEqual((TeachSummary.Outcome) objWithContext2, TeachSummary.Outcome.Failed.INSTANCE)) {
                failDraft(teachSession, TeachNotice.DraftFailed);
            }
            return Unit.INSTANCE;
        }
        failDraft(teachSession, TeachNotice.NoSteps);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCurrent(TeachSession snapshot) {
        boolean z;
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            z = Intrinsics.areEqual(teachSession != null ? teachSession.getId() : null, snapshot.getId()) && teachSession.getPhase() == TeachPhase.Drafting;
        }
        return z;
    }

    private final void adoptDraft(TeachSession snapshot, TeachRoute route, String draftId, TeachDraft.Result result) {
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            if (teachSession == null) {
                return;
            }
            if (Intrinsics.areEqual(teachSession.getId(), snapshot.getId()) && teachSession.getPhase() == TeachPhase.Drafting) {
                applyDraft(teachSession, route, draftId, result);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean commitDraft(TeachSession snapshot, TeachRoute route, String draftId, TeachDraft.Result result) {
        boolean z;
        Object objM9749constructorimpl;
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            z = false;
            if (Intrinsics.areEqual(teachSession != null ? teachSession.getId() : null, snapshot.getId()) && teachSession.getPhase() == TeachPhase.Drafting) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    TeachRuntime teachRuntime = this;
                    TeachPublish.INSTANCE.toPending(skills(), draftId, result.getSkill());
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    applyDraft(teachSession, route, draftId, result);
                    z = true;
                }
            }
        }
        return z;
    }

    private final void applyDraft(TeachSession cur, TeachRoute route, String draftId, TeachDraft.Result result) {
        this.draft = result.getSkill();
        this.folded = route.getFolded();
        this.basic = !result.getByModel();
        TeachSession teachSessionCopy = cur.copy((507 & 1) != 0 ? cur.id : null, (507 & 2) != 0 ? cur.goal : null, (507 & 4) != 0 ? cur.phase : TeachPhase.Reviewing, (507 & 8) != 0 ? cur.steps : null, (507 & 16) != 0 ? cur.truncated : false, (507 & 32) != 0 ? cur.draftId : draftId, (507 & 64) != 0 ? cur.updatedAt : System.currentTimeMillis(), (507 & 128) != 0 ? cur.acceptedName : null, (507 & 256) != 0 ? cur.byModel : Boolean.valueOf(result.getByModel()));
        this.session = teachSessionCopy;
        TeachFiles teachFiles = this.files;
        Intrinsics.checkNotNull(teachSessionCopy);
        teachFiles.save(teachSessionCopy);
        publish(null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.teach.TeachRuntime$launchWork$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TeachRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.teach.TeachRuntime$launchWork$1", f = "TeachRuntime.kt", i = {0}, l = {337}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class C17791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TeachSession $snapshot;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17791(TeachSession teachSession, Continuation<? super C17791> continuation) {
            super(2, continuation);
            this.$snapshot = teachSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17791 c17791 = TeachRuntime.this.new C17791(this.$snapshot, continuation);
            c17791.L$0 = obj;
            return c17791;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v12 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = (CoroutineScope) this.L$0;
                    this.label = 1;
                    Object objSummarize = TeachRuntime.this.summarize(this.$snapshot, this);
                    this = objSummarize;
                    if (objSummarize == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this = this;
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                TeachRuntime teachRuntime = TeachRuntime.this;
                TeachSession teachSession = this.$snapshot;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    teachRuntime.failDraft(teachSession, TeachNotice.DraftFailed);
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void launchWork(TeachSession snapshot) {
        Job job = this.work;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.work = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17791(snapshot, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #1 {, blocks: (B:50:0x00eb, B:52:0x00ef, B:55:0x00f3, B:57:0x0101, B:60:0x0105), top: B:70:0x00eb }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f3 A[Catch: all -> 0x0144, TRY_ENTER, TryCatch #1 {, blocks: (B:50:0x00eb, B:52:0x00ef, B:55:0x00f3, B:57:0x0101, B:60:0x0105), top: B:70:0x00eb }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0101 A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #1 {, blocks: (B:50:0x00eb, B:52:0x00ef, B:55:0x00f3, B:57:0x0101, B:60:0x0105), top: B:70:0x00eb }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0105 A[Catch: all -> 0x0144, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:50:0x00eb, B:52:0x00ef, B:55:0x00f3, B:57:0x0101, B:60:0x0105), top: B:70:0x00eb }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.wangzan101.mika.core.learn.teach.TeachSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v11, types: [kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.wangzan101.mika.core.learn.teach.TeachSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.wangzan101.mika.core.learn.teach.TeachSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.wangzan101.mika.core.learn.teach.TeachSession] */
    public final Object restoreDraft(TeachSession teachSession, Continuation<? super Unit> continuation) {
        C17811 c17811;
        ?? r5;
        Pair pair;
        List<String> listEmptyList;
        ?? r6;
        ?? r1;
        ?? r2;
        List<String> list;
        Boolean byModel;
        Object objWithContext;
        ?? r4;
        ?? r3;
        boolean zBooleanValue;
        ?? r7;
        ?? r8;
        TeachSession teachSession2;
        ?? r9 = teachSession;
        if (continuation instanceof C17811) {
            c17811 = (C17811) continuation;
            if ((c17811.label & Integer.MIN_VALUE) != 0) {
                c17811.label -= Integer.MIN_VALUE;
            } else {
                c17811 = new C17811(continuation);
            }
        } else {
            c17811 = new C17811(continuation);
        }
        Object objWithContext2 = c17811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r10 = c17811.label;
        try {
            try {
                if (r10 == 0) {
                    ResultKt.throwOnFailure(objWithContext2);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    TeachRuntime$restoreDraft$found$1 teachRuntime$restoreDraft$found$1 = new TeachRuntime$restoreDraft$found$1(this, r9, null);
                    c17811.L$0 = r9;
                    c17811.label = 1;
                    objWithContext2 = BuildersKt.withContext(io2, teachRuntime$restoreDraft$found$1, c17811);
                    r9 = r9;
                    if (objWithContext2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (r10 == 1) {
                        TeachSession teachSession3 = (TeachSession) c17811.L$0;
                        ResultKt.throwOnFailure(objWithContext2);
                        r9 = teachSession3;
                    } else {
                        if (r10 == 2) {
                            Pair pair2 = (Pair) c17811.L$1;
                            TeachSession teachSession4 = (TeachSession) c17811.L$0;
                            ResultKt.throwOnFailure(objWithContext2);
                            r9 = pair2;
                            r10 = teachSession4;
                            listEmptyList = (List) objWithContext2;
                            r1 = r9;
                            r6 = r10;
                            List<String> list2 = listEmptyList;
                            r2 = r1;
                            list = list2;
                            byModel = r6.getByModel();
                            if (byModel != null) {
                                zBooleanValue = byModel.booleanValue();
                                r8 = r2;
                                r7 = r6;
                            } else {
                                CoroutineDispatcher io3 = Dispatchers.getIO();
                                TeachRuntime$restoreDraft$byModel$1 teachRuntime$restoreDraft$byModel$1 = new TeachRuntime$restoreDraft$byModel$1(this, null);
                                c17811.L$0 = r6;
                                c17811.L$1 = r2;
                                c17811.L$2 = list;
                                c17811.label = 3;
                                objWithContext = BuildersKt.withContext(io3, teachRuntime$restoreDraft$byModel$1, c17811);
                                if (objWithContext == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r4 = r2;
                                objWithContext2 = objWithContext;
                                r3 = r6;
                            }
                            synchronized (this.lock) {
                                teachSession2 = this.session;
                                if (teachSession2 == null) {
                                    return Unit.INSTANCE;
                                }
                                if (!Intrinsics.areEqual(teachSession2.getId(), r7.getId())) {
                                    return Unit.INSTANCE;
                                }
                                this.draft = (PersonalSkill) r8.getSecond();
                                this.folded = list;
                                this.basic = !zBooleanValue;
                                TeachSession teachSessionCopy = teachSession2.copy((507 & 1) != 0 ? teachSession2.id : null, (507 & 2) != 0 ? teachSession2.goal : null, (507 & 4) != 0 ? teachSession2.phase : TeachPhase.Reviewing, (507 & 8) != 0 ? teachSession2.steps : null, (507 & 16) != 0 ? teachSession2.truncated : false, (507 & 32) != 0 ? teachSession2.draftId : (String) r8.getFirst(), (507 & 64) != 0 ? teachSession2.updatedAt : 0L, (507 & 128) != 0 ? teachSession2.acceptedName : null, (507 & 256) != 0 ? teachSession2.byModel : Boxing.boxBoolean(zBooleanValue));
                                this.session = teachSessionCopy;
                                TeachFiles teachFiles = this.files;
                                Intrinsics.checkNotNull(teachSessionCopy);
                                teachFiles.save(teachSessionCopy);
                                publish(null);
                                Unit unit = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            }
                        }
                        if (r10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list = (List) c17811.L$2;
                        Pair pair3 = (Pair) c17811.L$1;
                        TeachSession teachSession5 = (TeachSession) c17811.L$0;
                        ResultKt.throwOnFailure(objWithContext2);
                        r3 = teachSession5;
                        r4 = pair3;
                    }
                    r7 = r3;
                    zBooleanValue = ((Boolean) objWithContext2).booleanValue();
                    r8 = r4;
                    synchronized (this.lock) {
                        teachSession2 = this.session;
                        if (teachSession2 == null) {
                            return Unit.INSTANCE;
                        }
                        if (!Intrinsics.areEqual(teachSession2.getId(), r7.getId())) {
                            return Unit.INSTANCE;
                        }
                        this.draft = (PersonalSkill) r8.getSecond();
                        this.folded = list;
                        this.basic = !zBooleanValue;
                        TeachSession teachSessionCopy2 = teachSession2.copy((507 & 1) != 0 ? teachSession2.id : null, (507 & 2) != 0 ? teachSession2.goal : null, (507 & 4) != 0 ? teachSession2.phase : TeachPhase.Reviewing, (507 & 8) != 0 ? teachSession2.steps : null, (507 & 16) != 0 ? teachSession2.truncated : false, (507 & 32) != 0 ? teachSession2.draftId : (String) r8.getFirst(), (507 & 64) != 0 ? teachSession2.updatedAt : 0L, (507 & 128) != 0 ? teachSession2.acceptedName : null, (507 & 256) != 0 ? teachSession2.byModel : Boxing.boxBoolean(zBooleanValue));
                        this.session = teachSessionCopy2;
                        TeachFiles teachFiles2 = this.files;
                        Intrinsics.checkNotNull(teachSessionCopy2);
                        teachFiles2.save(teachSessionCopy2);
                        publish(null);
                        Unit unit2 = Unit.INSTANCE;
                        return Unit.INSTANCE;
                    }
                }
                r5 = r9;
                pair = (Pair) objWithContext2;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                listEmptyList = CollectionsKt.emptyList();
                r1 = r9;
                r6 = r10;
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused2) {
            r5 = r9;
            pair = null;
        }
        if (pair == null) {
            publish(TeachNotice.DraftFailed);
            return Unit.INSTANCE;
        }
        CoroutineDispatcher io4 = Dispatchers.getIO();
        TeachRuntime$restoreDraft$routeFolded$1 teachRuntime$restoreDraft$routeFolded$1 = new TeachRuntime$restoreDraft$routeFolded$1(this, r5, null);
        c17811.L$0 = r5;
        c17811.L$1 = pair;
        c17811.label = 2;
        objWithContext2 = BuildersKt.withContext(io4, teachRuntime$restoreDraft$routeFolded$1, c17811);
        r9 = pair;
        r10 = r5;
        if (objWithContext2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        listEmptyList = (List) objWithContext2;
        r1 = r9;
        r6 = r10;
        List<String> list3 = listEmptyList;
        r2 = r1;
        list = list3;
        byModel = r6.getByModel();
        if (byModel != null) {
            zBooleanValue = byModel.booleanValue();
            r8 = r2;
            r7 = r6;
        } else {
            CoroutineDispatcher io5 = Dispatchers.getIO();
            TeachRuntime$restoreDraft$byModel$1 teachRuntime$restoreDraft$byModel$2 = new TeachRuntime$restoreDraft$byModel$1(this, null);
            c17811.L$0 = r6;
            c17811.L$1 = r2;
            c17811.L$2 = list;
            c17811.label = 3;
            objWithContext = BuildersKt.withContext(io5, teachRuntime$restoreDraft$byModel$2, c17811);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            r4 = r2;
            objWithContext2 = objWithContext;
            r3 = r6;
            r7 = r3;
            zBooleanValue = ((Boolean) objWithContext2).booleanValue();
            r8 = r4;
        }
        synchronized (this.lock) {
            teachSession2 = this.session;
            if (teachSession2 == null) {
                return Unit.INSTANCE;
            }
            if (!Intrinsics.areEqual(teachSession2.getId(), r7.getId())) {
                return Unit.INSTANCE;
            }
            this.draft = (PersonalSkill) r8.getSecond();
            this.folded = list;
            this.basic = !zBooleanValue;
            TeachSession teachSessionCopy3 = teachSession2.copy((507 & 1) != 0 ? teachSession2.id : null, (507 & 2) != 0 ? teachSession2.goal : null, (507 & 4) != 0 ? teachSession2.phase : TeachPhase.Reviewing, (507 & 8) != 0 ? teachSession2.steps : null, (507 & 16) != 0 ? teachSession2.truncated : false, (507 & 32) != 0 ? teachSession2.draftId : (String) r8.getFirst(), (507 & 64) != 0 ? teachSession2.updatedAt : 0L, (507 & 128) != 0 ? teachSession2.acceptedName : null, (507 & 256) != 0 ? teachSession2.byModel : Boxing.boxBoolean(zBooleanValue));
            this.session = teachSessionCopy3;
            TeachFiles teachFiles3 = this.files;
            Intrinsics.checkNotNull(teachSessionCopy3);
            teachFiles3.save(teachSessionCopy3);
            publish(null);
            Unit unit3 = Unit.INSTANCE;
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failDraft(TeachSession snapshot, TeachNotice notice) {
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            if (Intrinsics.areEqual(teachSession != null ? teachSession.getId() : null, snapshot.getId()) && teachSession.getPhase() == TeachPhase.Drafting) {
                this.session = teachSession.copy((507 & 1) != 0 ? teachSession.id : null, (507 & 2) != 0 ? teachSession.goal : null, (507 & 4) != 0 ? teachSession.phase : TeachPhase.Reviewing, (507 & 8) != 0 ? teachSession.steps : null, (507 & 16) != 0 ? teachSession.truncated : false, (507 & 32) != 0 ? teachSession.draftId : null, (507 & 64) != 0 ? teachSession.updatedAt : System.currentTimeMillis(), (507 & 128) != 0 ? teachSession.acceptedName : null, (507 & 256) != 0 ? teachSession.byModel : null);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    TeachRuntime teachRuntime = this;
                    TeachFiles teachFiles = this.files;
                    TeachSession teachSession2 = this.session;
                    Intrinsics.checkNotNull(teachSession2);
                    teachFiles.save(teachSession2);
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                publish(notice);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object build(TeachSession teachSession, TeachRoute teachRoute, ChatModel chatModel, Continuation<? super TeachDraft.Result> continuation) {
        final PersonalSkills personalSkillsSkills = skills();
        final GuideCatalog guideCatalogLoadBundled$default = GuideCatalog.Companion.loadBundled$default(GuideCatalog.INSTANCE, null, 1, null);
        return TeachDraft.INSTANCE.draft(teachSession, teachRoute, chatModel, TaskToolsKt.knownToolNames(), ToolIndex.nameOf$default(TaskToolsKt.knownTools(), Verb.RunBundledScript, null, 2, null), guideCatalogLoadBundled$default.runnableScripts(), new Function1() { // from class: com.wangzan101.mika.teach.TeachRuntime$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TeachRuntime.build$lambda$34(personalSkillsSkills, guideCatalogLoadBundled$default, (String) obj));
            }
        }, System.currentTimeMillis(), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:? A[LOOP:0: B:21:0x0052->B:31:?, LOOP_END, SYNTHETIC] */
    public static final boolean build$lambda$34(PersonalSkills personalSkills, GuideCatalog guideCatalog, String name) {
        List<GuideInfo> items;
        Iterator<T> it;
        Intrinsics.checkNotNullParameter(name, "name");
        if (personalSkills.get(name) == null) {
            List<PersonalSkill> listPending = personalSkills.pending();
            if ((listPending instanceof Collection) && listPending.isEmpty()) {
                items = guideCatalog.getItems();
                if (items instanceof Collection) {
                    it = items.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((GuideInfo) it.next()).getName(), name)) {
                        }
                    }
                } else {
                    it = items.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((GuideInfo) it.next()).getName(), name)) {
                        }
                    }
                }
                return false;
            }
            Iterator<T> it2 = listPending.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((PersonalSkill) it2.next()).getName(), name)) {
                }
            }
            items = guideCatalog.getItems();
            if ((items instanceof Collection) || !items.isEmpty()) {
                it = items.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((GuideInfo) it.next()).getName(), name)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TeachRoute foldRoute(TeachSession snapshot) {
        return TeachRoute.INSTANCE.fold(snapshot.getSteps(), TeachApps.INSTANCE.launchers(this.app), TeachApps.INSTANCE.defaultBrowsers(this.app), new Function1() { // from class: com.wangzan101.mika.teach.TeachRuntime$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TeachRuntime.foldRoute$lambda$35(this.f$0, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String foldRoute$lambda$35(TeachRuntime teachRuntime, String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return TeachApps.INSTANCE.label(teachRuntime.app, pkg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ChatModel model() {
        ProviderStore providerStore = ProviderStore.INSTANCE.get(this.app);
        ChatModel chatModelM8367modelForp1OjvMs$default = ProviderModelFactoryKt.m8367modelForp1OjvMs$default(providerStore, ModelRole.Light, null, 2, null);
        return chatModelM8367modelForp1OjvMs$default == null ? ProviderModelFactoryKt.m8367modelForp1OjvMs$default(providerStore, ModelRole.Main, null, 2, null) : chatModelM8367modelForp1OjvMs$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PersonalSkills skills() {
        Context applicationContext = this.app.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        return ((MikaApp) applicationContext).getMemory().skills();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void interrupt() {
        loseWatch();
    }

    private final void loseWatch() {
        boolean z;
        TeachPhase teachPhaseAfterControlLost;
        this.chip.hide();
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            z = false;
            if (teachSession != null && (teachPhaseAfterControlLost = TeachWatch.INSTANCE.afterControlLost(teachSession.getPhase())) != teachSession.getPhase()) {
                TeachSession teachSessionCopy = teachSession.copy((507 & 1) != 0 ? teachSession.id : null, (507 & 2) != 0 ? teachSession.goal : null, (507 & 4) != 0 ? teachSession.phase : teachPhaseAfterControlLost, (507 & 8) != 0 ? teachSession.steps : null, (507 & 16) != 0 ? teachSession.truncated : false, (507 & 32) != 0 ? teachSession.draftId : null, (507 & 64) != 0 ? teachSession.updatedAt : System.currentTimeMillis(), (507 & 128) != 0 ? teachSession.acceptedName : null, (507 & 256) != 0 ? teachSession.byModel : null);
                this.session = teachSessionCopy;
                TeachFiles teachFiles = this.files;
                Intrinsics.checkNotNull(teachSessionCopy);
                teachFiles.save(teachSessionCopy);
                z = true;
            }
        }
        TeachNotifier.INSTANCE.cancel(this.app);
        if (z) {
            publish(TeachNotice.WatchLost);
        }
    }

    private final void openReview() {
        Intent intentPutExtra = TaskService.Companion.openAppIntent$app_release$default(TaskService.INSTANCE, this.app, null, 2, null).putExtra(MainActivity.EXTRA_OPEN_TEACH, true);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            TeachRuntime teachRuntime = this;
            this.app.startActivity(intentPutExtra);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void setPhase(TeachPhase next, TeachPhase from) {
        synchronized (this.lock) {
            TeachSession teachSession = this.session;
            if (teachSession == null) {
                return;
            }
            if (teachSession.getPhase() != from) {
                return;
            }
            TeachSession teachSessionCopy = teachSession.copy((507 & 1) != 0 ? teachSession.id : null, (507 & 2) != 0 ? teachSession.goal : null, (507 & 4) != 0 ? teachSession.phase : next, (507 & 8) != 0 ? teachSession.steps : null, (507 & 16) != 0 ? teachSession.truncated : false, (507 & 32) != 0 ? teachSession.draftId : null, (507 & 64) != 0 ? teachSession.updatedAt : System.currentTimeMillis(), (507 & 128) != 0 ? teachSession.acceptedName : null, (507 & 256) != 0 ? teachSession.byModel : null);
            this.session = teachSessionCopy;
            TeachFiles teachFiles = this.files;
            Intrinsics.checkNotNull(teachSessionCopy);
            teachFiles.save(teachSessionCopy);
            publish(null);
            Unit unit = Unit.INSTANCE;
            TeachNotifier.INSTANCE.tryShow(this.app, next);
        }
    }

    private final boolean busy() {
        return this.tasks.getBusy().getValue().booleanValue() || !this.tasks.getRuns().getValue().isEmpty();
    }

    private final void publish(TeachNotice notice) {
        MutableStateFlow<TeachUi> mutableStateFlow = this._ui;
        TeachUi value = mutableStateFlow.getValue();
        TeachSession teachSession = this.session;
        mutableStateFlow.setValue(TeachUi.copy$default(value, teachSession, notice, null, this.draft, this.folded, this.basic, teachSession != null ? teachSession.getAcceptedName() : null, 4, null));
    }

    private final TeachNotice fail(TeachNotice notice) {
        MutableStateFlow<TeachUi> mutableStateFlow = this._ui;
        mutableStateFlow.setValue(TeachUi.copy$default(mutableStateFlow.getValue(), null, notice, null, null, null, false, null, 125, null));
        return notice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String newId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
    }
}
