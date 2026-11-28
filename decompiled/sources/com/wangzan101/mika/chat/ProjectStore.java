package com.wangzan101.mika.chat;

import android.content.Context;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: ProjectStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0007\u0010\u000bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u0019J\u001b\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120!2\u0006\u0010\"\u001a\u00020\u0019¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120!2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u0019¢\u0006\u0004\b&\u0010'J\u000e\u0010(\u001a\u00020)2\u0006\u0010\u001f\u001a\u00020\u0019J\u0010\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0019H\u0002J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0012H\u0002J\u0016\u0010/\u001a\u00020-2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00063"}, d2 = {"Lcom/wangzan101/mika/chat/ProjectStore;", "", "dir", "Ljava/io/File;", "clock", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "file", "json", "Lkotlinx/serialization/json/Json;", "_projects", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/chat/Project;", "projects", "Lkotlinx/coroutines/flow/StateFlow;", "getProjects", "()Lkotlinx/coroutines/flow/StateFlow;", "_deletions", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "deletions", "Lkotlinx/coroutines/flow/SharedFlow;", "getDeletions", "()Lkotlinx/coroutines/flow/SharedFlow;", "get", "id", "create", "Lkotlin/Result;", "name", "create-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "rename", "rename-gIAlu-s", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "delete", "", "normalizeName", "raw", "validate", "", "project", "save", "list", "load", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProjectStore {
    public static final int MAX_NAME = 80;
    private final MutableSharedFlow<String> _deletions;
    private final MutableStateFlow<List<Project>> _projects;
    private final Function0<Long> clock;
    private final SharedFlow<String> deletions;
    private final File dir;
    private final File file;
    private final Json json;
    private final StateFlow<List<Project>> projects;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex ID = new Regex("[A-Za-z0-9_-]{1,64}");

    public ProjectStore(File dir, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.dir = dir;
        this.clock = clock;
        this.file = new File(dir, "projects-v1.json");
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.chat.ProjectStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProjectStore.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        MutableStateFlow<List<Project>> MutableStateFlow = StateFlowKt.MutableStateFlow(load());
        this._projects = MutableStateFlow;
        this.projects = FlowKt.asStateFlow(MutableStateFlow);
        MutableSharedFlow<String> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 32, null, 5, null);
        this._deletions = mutableSharedFlowMutableSharedFlow$default;
        this.deletions = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ProjectStore$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProjectStore.kt */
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

    public /* synthetic */ ProjectStore(File file, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProjectStore(Context context) {
        this(new File(context.getFilesDir(), "projects"), null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setPrettyPrint(true);
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public final StateFlow<List<Project>> getProjects() {
        return this.projects;
    }

    public final SharedFlow<String> getDeletions() {
        return this.deletions;
    }

    public final Project get(String id) {
        Object obj = null;
        if (id == null) {
            return null;
        }
        if (!INSTANCE.isValidId(id)) {
            id = null;
        }
        if (id == null) {
            return null;
        }
        for (Object obj2 : this._projects.getValue()) {
            if (Intrinsics.areEqual(((Project) obj2).getId(), id)) {
                obj = obj2;
                break;
            }
        }
        return (Project) obj;
    }

    /* JADX INFO: renamed from: create-IoAF18A, reason: not valid java name */
    public final synchronized Object m7207createIoAF18A(String name) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Result.Companion companion = Result.INSTANCE;
            ProjectStore projectStore = this;
            String strNormalizeName = normalizeName(name);
            long jLongValue = this.clock.invoke().longValue();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Project project = new Project(string, strNormalizeName, jLongValue, jLongValue);
            validate(project);
            save(CollectionsKt.plus((Collection<? extends Project>) this._projects.getValue(), project));
            objM9749constructorimpl = Result.m9749constructorimpl(project);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return objM9749constructorimpl;
    }

    /* JADX INFO: renamed from: rename-gIAlu-s, reason: not valid java name */
    public final synchronized Object m7208renamegIAlus(String id, String name) {
        Object objM9749constructorimpl;
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Result.Companion companion = Result.INSTANCE;
            ProjectStore projectStore = this;
            if (!INSTANCE.isValidId(id)) {
                throw new IllegalArgumentException("invalid project id".toString());
            }
            String strNormalizeName = normalizeName(name);
            Iterator<T> it = this._projects.getValue().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Project) next).getId(), id));
            Project project = (Project) next;
            if (project == null) {
                throw new IllegalStateException("project not found".toString());
            }
            Project projectCopy$default = Project.copy$default(project, null, strNormalizeName, 0L, this.clock.invoke().longValue(), 5, null);
            validate(projectCopy$default);
            List<Project> value = this._projects.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
            for (Project project2 : value) {
                if (Intrinsics.areEqual(project2.getId(), id)) {
                    project2 = projectCopy$default;
                }
                arrayList.add(project2);
            }
            save(arrayList);
            objM9749constructorimpl = Result.m9749constructorimpl(projectCopy$default);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return objM9749constructorimpl;
    }

    public final synchronized boolean delete(String id) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(id, "id");
        Project project = get(id);
        if (project == null) {
            return false;
        }
        List<Project> value = this._projects.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (!Intrinsics.areEqual(((Project) obj).getId(), project.getId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        try {
            Result.Companion companion = Result.INSTANCE;
            ProjectStore projectStore = this;
            save(arrayList2);
            this._deletions.tryEmit(project.getId());
            objM9749constructorimpl = Result.m9749constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    private final String normalizeName(String raw) {
        String string = StringsKt.trim((CharSequence) raw).toString();
        if (string.length() <= 0) {
            throw new IllegalArgumentException("name is required".toString());
        }
        if (string.length() <= 80) {
            return string;
        }
        throw new IllegalArgumentException("name is too long".toString());
    }

    private final void validate(Project project) {
        if (!INSTANCE.isValidId(project.getId())) {
            throw new IllegalArgumentException("invalid project id".toString());
        }
        if (StringsKt.isBlank(project.getName())) {
            throw new IllegalArgumentException("name is required".toString());
        }
        if (project.getName().length() > 80) {
            throw new IllegalArgumentException("name is too long".toString());
        }
    }

    private final synchronized void save(List<Project> list) {
        this.dir.mkdirs();
        Json json = this.json;
        ProjectFile projectFile = new ProjectFile(0, list, 1, (DefaultConstructorMarker) null);
        json.getSerializersModule();
        String strEncodeToString = json.encodeToString(ProjectFile.INSTANCE.serializer(), projectFile);
        File file = new File(this.dir, this.file.getName() + ".tmp");
        FilesKt.writeText$default(file, strEncodeToString, null, 2, null);
        try {
            Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception unused) {
            if (!file.renameTo(this.file)) {
                FilesKt.writeText$default(this.file, strEncodeToString, null, 2, null);
                file.delete();
            }
        }
        this._projects.setValue(list);
    }

    private final List<Project> load() {
        Object objM9749constructorimpl;
        if (!this.file.isFile()) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ProjectStore projectStore = this;
            Json json = this.json;
            String text$default = FilesKt.readText$default(this.file, null, 1, null);
            json.getSerializersModule();
            List<Project> projects = ((ProjectFile) json.decodeFromString(ProjectFile.INSTANCE.serializer(), text$default)).getProjects();
            ArrayList arrayList = new ArrayList();
            for (Object obj : projects) {
                Project project = (Project) obj;
                if (INSTANCE.isValidId(project.getId()) && !StringsKt.isBlank(project.getName())) {
                    arrayList.add(obj);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (hashSet.add(((Project) obj2).getId())) {
                    arrayList2.add(obj2);
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(arrayList2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ProjectStore projectStore2 = this;
                Result.m9749constructorimpl(Boolean.valueOf(this.file.renameTo(new File(this.dir, this.file.getName() + ".bad-" + this.clock.invoke()))));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            objM9749constructorimpl = CollectionsKt.emptyList();
        }
        return (List) objM9749constructorimpl;
    }

    /* JADX INFO: compiled from: ProjectStore.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/chat/ProjectStore$Companion;", "", "<init>", "()V", "MAX_NAME", "", "ID", "Lkotlin/text/Regex;", "isValidId", "", "id", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isValidId(String id) {
            return id != null && ProjectStore.ID.matches(id);
        }
    }
}
