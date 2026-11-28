package com.wangzan101.mika.memory;

import android.content.Context;
import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.learn.memory.MemoryItem;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.memory.ProfileStore;
import com.wangzan101.mika.core.learn.memory.TaskMemoryStore;
import com.wangzan101.mika.knowledge.AppKnowledgeFiles;
import com.wangzan101.mika.knowledge.FileScreenMapStore;
import com.wangzan101.mika.settings.KeyCipherKt;
import com.wangzan101.mika.settings.MemorySettings;
import com.wangzan101.mika.skills.PersonalSkillFiles;
import java.io.File;
import java.security.KeyStore;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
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

/* JADX INFO: compiled from: MemoryRuntime.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\b\u0007\u0018\u0000 82\u00020\u0001:\u000278B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010(J\u000e\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020\"J\u0012\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000202010$J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u00103\u001a\u00020,J\u0016\u00104\u001a\u00020,2\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020!\u0018\u000106R\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR \u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 0$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0$¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&¨\u00069"}, d2 = {"Lcom/wangzan101/mika/memory/MemoryRuntime;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "file", "Lcom/wangzan101/mika/memory/EncryptedMemoryFile;", "store", "Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", "skills", "Lcom/wangzan101/mika/skills/PersonalSkillFiles;", "settings", "Lcom/wangzan101/mika/settings/MemorySettings;", Scopes.PROFILE, "Lcom/wangzan101/mika/core/learn/memory/ProfileStore;", "appKnowledge", "Lcom/wangzan101/mika/knowledge/AppKnowledgeFiles;", "screenMaps", "Lcom/wangzan101/mika/knowledge/FileScreenMapStore;", "taskMemoryFile", "Lcom/wangzan101/mika/memory/TaskMemoryFile;", "taskMemory", "Lcom/wangzan101/mika/core/learn/memory/TaskMemoryStore;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "_notes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "Lcom/wangzan101/mika/memory/RunNotes;", "notes", "Lkotlinx/coroutines/flow/StateFlow;", "getNotes", "()Lkotlinx/coroutines/flow/StateFlow;", "_open", "Lcom/wangzan101/mika/memory/MemoryOpen;", "openRequest", "getOpenRequest", "requestOpen", "", "o", "publish", "n", "items", "", "Lcom/wangzan101/mika/core/learn/memory/MemoryItem;", "wipeAll", "stripMemory", "ids", "", "Owner", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryRuntime {
    public static final String KEY_ALIAS = "mika-memory";
    private final MutableStateFlow<Map<String, RunNotes>> _notes;
    private final MutableStateFlow<MemoryOpen> _open;
    private final Context app;
    private AppKnowledgeFiles appKnowledge;
    private EncryptedMemoryFile file;
    private final StateFlow<Map<String, RunNotes>> notes;
    private final StateFlow<MemoryOpen> openRequest;
    private ProfileStore profile;
    private final CoroutineScope scope;
    private FileScreenMapStore screenMaps;
    private MemorySettings settings;
    private PersonalSkillFiles skills;
    private MemoryStore store;
    private TaskMemoryStore taskMemory;
    private TaskMemoryFile taskMemoryFile;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MemoryRuntime.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/memory/MemoryRuntime$Owner;", "", "memory", "Lcom/wangzan101/mika/memory/MemoryRuntime;", "getMemory", "()Lcom/wangzan101/mika/memory/MemoryRuntime;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Owner {
        MemoryRuntime getMemory();
    }

    public MemoryRuntime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.app = context.getApplicationContext();
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        MutableStateFlow<Map<String, RunNotes>> MutableStateFlow = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this._notes = MutableStateFlow;
        this.notes = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<MemoryOpen> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._open = MutableStateFlow2;
        this.openRequest = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final StateFlow<Map<String, RunNotes>> getNotes() {
        return this.notes;
    }

    public final StateFlow<MemoryOpen> getOpenRequest() {
        return this.openRequest;
    }

    public final void requestOpen(MemoryOpen o) {
        this._open.setValue(o);
    }

    public final void publish(RunNotes n) {
        Map<String, RunNotes> value;
        Intrinsics.checkNotNullParameter(n, "n");
        MutableStateFlow<Map<String, RunNotes>> mutableStateFlow = this._notes;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, MapsKt.plus(value, TuplesKt.to(n.getRunId(), n))));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.memory.MemoryRuntime$items$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MemoryRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.memory.MemoryRuntime$items$1", f = "MemoryRuntime.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    static final class C15511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableStateFlow<List<MemoryItem>> $out;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15511(MutableStateFlow<List<MemoryItem>> mutableStateFlow, Continuation<? super C15511> continuation) {
            super(2, continuation);
            this.$out = mutableStateFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15511 c15511 = MemoryRuntime.this.new C15511(this.$out, continuation);
            c15511.L$0 = obj;
            return c15511;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            StateFlow<List<MemoryItem>> items;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MemoryRuntime memoryRuntime = MemoryRuntime.this;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(memoryRuntime.store());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                MemoryStore memoryStore = (MemoryStore) objM9749constructorimpl;
                if (memoryStore == null || (items = memoryStore.getItems()) == null) {
                    return Unit.INSTANCE;
                }
                final MutableStateFlow<List<MemoryItem>> mutableStateFlow = this.$out;
                this.label = 1;
                if (items.collect(new FlowCollector() { // from class: com.wangzan101.mika.memory.MemoryRuntime.items.1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<MemoryItem>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<MemoryItem> list, Continuation<? super Unit> continuation) {
                        mutableStateFlow.setValue(list);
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

    public final StateFlow<List<MemoryItem>> items() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new C15511(MutableStateFlow, null), 2, null);
        return FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.memory.MemoryRuntime$file$1, reason: invalid class name */
    /* JADX INFO: compiled from: MemoryRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public final synchronized EncryptedMemoryFile file() {
        EncryptedMemoryFile encryptedMemoryFile;
        encryptedMemoryFile = this.file;
        if (encryptedMemoryFile == null) {
            File filesDir = this.app.getFilesDir();
            Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
            encryptedMemoryFile = new EncryptedMemoryFile(filesDir, KeyCipherKt.KeystoreKeyCipher(KEY_ALIAS), AnonymousClass1.INSTANCE);
            this.file = encryptedMemoryFile;
        }
        return encryptedMemoryFile;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.memory.MemoryRuntime$store$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MemoryRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C15521 extends FunctionReferenceImpl implements Function0<Long> {
        public static final C15521 INSTANCE = new C15521();

        C15521() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public final synchronized MemoryStore store() {
        MemoryStore memoryStore;
        memoryStore = this.store;
        if (memoryStore == null) {
            memoryStore = new MemoryStore(file(), C15521.INSTANCE, new Function0() { // from class: com.wangzan101.mika.memory.MemoryRuntime$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MemoryRuntime.store$lambda$2();
                }
            }, 0, new Function0() { // from class: com.wangzan101.mika.memory.MemoryRuntime$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(MemoryRuntime.store$lambda$3(this.f$0));
                }
            }, 8, null);
            this.store = memoryStore;
        }
        return memoryStore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String store$lambda$2() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean store$lambda$3(MemoryRuntime memoryRuntime) {
        return memoryRuntime.settings().getSwitches().getValue().getInferMemories();
    }

    public final synchronized PersonalSkillFiles skills() {
        PersonalSkillFiles personalSkillFiles;
        personalSkillFiles = this.skills;
        if (personalSkillFiles == null) {
            File filesDir = this.app.getFilesDir();
            Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
            personalSkillFiles = new PersonalSkillFiles(filesDir);
            this.skills = personalSkillFiles;
        }
        return personalSkillFiles;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String profile$lambda$6() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final synchronized ProfileStore profile() {
        ProfileStore profileStore;
        profileStore = this.profile;
        if (profileStore == null) {
            profileStore = new ProfileStore(new FileProfileBackend(new File(this.app.getFilesDir(), "memory/profile.bin"), KeyCipherKt.KeystoreKeyCipher(KEY_ALIAS)), null, new Function0() { // from class: com.wangzan101.mika.memory.MemoryRuntime$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MemoryRuntime.profile$lambda$6();
                }
            }, 0, 10, null);
            this.profile = profileStore;
        }
        return profileStore;
    }

    public final synchronized AppKnowledgeFiles appKnowledge() {
        AppKnowledgeFiles appKnowledgeFiles;
        appKnowledgeFiles = this.appKnowledge;
        if (appKnowledgeFiles == null) {
            File filesDir = this.app.getFilesDir();
            Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
            appKnowledgeFiles = new AppKnowledgeFiles(filesDir);
            this.appKnowledge = appKnowledgeFiles;
        }
        return appKnowledgeFiles;
    }

    public final synchronized FileScreenMapStore screenMaps() {
        FileScreenMapStore fileScreenMapStore;
        fileScreenMapStore = this.screenMaps;
        if (fileScreenMapStore == null) {
            File filesDir = this.app.getFilesDir();
            Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
            fileScreenMapStore = new FileScreenMapStore(filesDir);
            this.screenMaps = fileScreenMapStore;
        }
        return fileScreenMapStore;
    }

    public final synchronized MemorySettings settings() {
        MemorySettings memorySettings;
        memorySettings = this.settings;
        if (memorySettings == null) {
            memorySettings = new MemorySettings(new File(this.app.getFilesDir(), "memory_settings.json"));
            this.settings = memorySettings;
        }
        return memorySettings;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.memory.MemoryRuntime$taskMemoryFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MemoryRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C15541 extends FunctionReferenceImpl implements Function0<Long> {
        public static final C15541 INSTANCE = new C15541();

        C15541() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public final synchronized TaskMemoryFile taskMemoryFile() {
        TaskMemoryFile taskMemoryFile;
        taskMemoryFile = this.taskMemoryFile;
        if (taskMemoryFile == null) {
            File filesDir = this.app.getFilesDir();
            Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
            taskMemoryFile = new TaskMemoryFile(filesDir, KeyCipherKt.KeystoreKeyCipher(KEY_ALIAS), C15541.INSTANCE);
            this.taskMemoryFile = taskMemoryFile;
        }
        return taskMemoryFile;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.memory.MemoryRuntime$taskMemory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MemoryRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C15531 extends FunctionReferenceImpl implements Function0<Long> {
        public static final C15531 INSTANCE = new C15531();

        C15531() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String taskMemory$lambda$12() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final synchronized TaskMemoryStore taskMemory() {
        TaskMemoryStore taskMemoryStore;
        taskMemoryStore = this.taskMemory;
        if (taskMemoryStore == null) {
            taskMemoryStore = new TaskMemoryStore(taskMemoryFile(), C15531.INSTANCE, new Function0() { // from class: com.wangzan101.mika.memory.MemoryRuntime$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MemoryRuntime.taskMemory$lambda$12();
                }
            }, 0, 8, null);
            this.taskMemory = taskMemoryStore;
        }
        return taskMemoryStore;
    }

    public final synchronized void wipeAll() {
        Map<String, RunNotes> value;
        LinkedHashMap linkedHashMap;
        store().clearAll();
        file().wipe();
        taskMemory().clearAll();
        taskMemoryFile().wipe();
        try {
            Result.Companion companion = Result.INSTANCE;
            MemoryRuntime memoryRuntime = this;
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry(KEY_ALIAS);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        FilesKt.deleteRecursively(new File(this.app.getFilesDir(), "skills"));
        FilesKt.deleteRecursively(new File(this.app.getFilesDir(), "knowledge/app-drafts"));
        FilesKt.deleteRecursively(new File(this.app.getFilesDir(), "knowledge/apps"));
        stripMemory(null);
        MutableStateFlow<Map<String, RunNotes>> mutableStateFlow = this._notes;
        do {
            value = mutableStateFlow.getValue();
            Map<String, RunNotes> map = value;
            linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
            for (Object obj : map.entrySet()) {
                linkedHashMap.put(((Map.Entry) obj).getKey(), RunNotes.copy$default((RunNotes) ((Map.Entry) obj).getValue(), null, null, null, null, CollectionsKt.emptyList(), 15, null));
            }
        } while (!mutableStateFlow.compareAndSet(value, linkedHashMap));
    }

    private static final boolean stripMemory$keep(Set<String> set, String str) {
        return (set == null || set.contains(str)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c2, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c3, code lost:
    
        r15 = kotlin.Result.INSTANCE;
        kotlin.Result.m9749constructorimpl(kotlin.ResultKt.createFailure(r14));
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00cc, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void stripMemory(java.util.Set<java.lang.String> r15) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.memory.MemoryRuntime.stripMemory(java.util.Set):void");
    }

    /* JADX INFO: compiled from: MemoryRuntime.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/memory/MemoryRuntime$Companion;", "", "<init>", "()V", "KEY_ALIAS", "", "of", "Lcom/wangzan101/mika/memory/MemoryRuntime;", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MemoryRuntime of(Context context) {
            MemoryRuntime memory;
            Intrinsics.checkNotNullParameter(context, "context");
            Object applicationContext = context.getApplicationContext();
            Owner owner = applicationContext instanceof Owner ? (Owner) applicationContext : null;
            if (owner == null || (memory = owner.getMemory()) == null) {
                throw new IllegalStateException(("the Application (" + context.getApplicationContext().getClass().getName() + ") must implement MemoryRuntime.Owner to give the memory runtime").toString());
            }
            return memory;
        }
    }
}
