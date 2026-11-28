package com.wangzan101.mika.chat;

import com.wangzan101.mika.settings.KeyCipher;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: SavedChecklists.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u001c\u001a\u00020\u0012J4\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020 2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&J\u0018\u0010'\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"J\u0018\u0010(\u001a\u0004\u0018\u00010\u001e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/chat/SavedChecklistStore;", "", "file", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "clock", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;Lkotlin/jvm/functions/Function0;)V", "json", "Lkotlinx/serialization/json/Json;", "_items", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/chat/SavedChecklist;", "_readError", "", "_loaded", "items", "Lkotlinx/coroutines/flow/StateFlow;", "getItems", "()Lkotlinx/coroutines/flow/StateFlow;", "readError", "getReadError", "loaded", "getLoaded", "load", "save", "Lcom/wangzan101/mika/chat/ChecklistError;", "id", "", "expectedVersion", "", TerminalActivity.EXTRA_TITLE, "body", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/chat/ChecklistSource;", "delete", "commit", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SavedChecklistStore {
    public static final int CONTENT_MAX = 12000;
    public static final String FILE = "saved-checklists-v1.bin";
    public static final int MAX_LISTS = 30;
    public static final int MAX_REVISIONS = 10;
    public static final int TITLE_MAX = 100;
    private final MutableStateFlow<List<SavedChecklist>> _items;
    private final MutableStateFlow<Boolean> _loaded;
    private final MutableStateFlow<Boolean> _readError;
    private final KeyCipher cipher;
    private final Function0<Long> clock;
    private final File file;
    private final StateFlow<List<SavedChecklist>> items;
    private final Json json;
    private final StateFlow<Boolean> loaded;
    private final StateFlow<Boolean> readError;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public SavedChecklistStore(File file, KeyCipher cipher, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.file = file;
        this.cipher = cipher;
        this.clock = clock;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.chat.SavedChecklistStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SavedChecklistStore.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        MutableStateFlow<List<SavedChecklist>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._items = MutableStateFlow;
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this._readError = MutableStateFlow2;
        MutableStateFlow<Boolean> MutableStateFlow3 = StateFlowKt.MutableStateFlow(false);
        this._loaded = MutableStateFlow3;
        this.items = FlowKt.asStateFlow(MutableStateFlow);
        this.readError = FlowKt.asStateFlow(MutableStateFlow2);
        this.loaded = FlowKt.asStateFlow(MutableStateFlow3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.chat.SavedChecklistStore$1, reason: invalid class name */
    /* JADX INFO: compiled from: SavedChecklists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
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

    public /* synthetic */ SavedChecklistStore(File file, KeyCipher keyCipher, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, keyCipher, (i & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final StateFlow<List<SavedChecklist>> getItems() {
        return this.items;
    }

    public final StateFlow<Boolean> getReadError() {
        return this.readError;
    }

    public final StateFlow<Boolean> getLoaded() {
        return this.loaded;
    }

    public final synchronized boolean load() {
        List<SavedChecklist> listEmptyList;
        boolean z = true;
        if (this._loaded.getValue().booleanValue()) {
            return true;
        }
        try {
            if (this.file.exists()) {
                Json json = this.json;
                String str = new String(this.cipher.decrypt(FilesKt.readBytes(this.file)), Charsets.UTF_8);
                json.getSerializersModule();
                listEmptyList = (List) json.decodeFromString(new ArrayListSerializer(SavedChecklist.INSTANCE.serializer()), str);
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (listEmptyList.size() <= 30) {
                List<SavedChecklist> list = listEmptyList;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((SavedChecklist) it.next()).getId());
                }
                if (CollectionsKt.distinct(arrayList).size() == listEmptyList.size()) {
                    List<SavedChecklist> list2 = listEmptyList;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        for (SavedChecklist savedChecklist : list2) {
                            if (!StringsKt.isBlank(savedChecklist.getId()) && !savedChecklist.getRevisions().isEmpty() && savedChecklist.getRevisions().size() <= 10) {
                                List<ChecklistRevision> revisions = savedChecklist.getRevisions();
                                if (!(revisions instanceof Collection) || !revisions.isEmpty()) {
                                    for (ChecklistRevision checklistRevision : revisions) {
                                        if (checklistRevision.getVersion() <= 0 || INSTANCE.valid(checklistRevision.getTitle(), checklistRevision.getBody()) != null || (checklistRevision.getSource() != null && checklistRevision.getSource().getText().length() > 12000)) {
                                        }
                                    }
                                }
                                List<Pair> listZipWithNext = CollectionsKt.zipWithNext(savedChecklist.getRevisions());
                                if (!(listZipWithNext instanceof Collection) || !listZipWithNext.isEmpty()) {
                                    for (Pair pair : listZipWithNext) {
                                        if (((ChecklistRevision) pair.component1()).getVersion() > ((ChecklistRevision) pair.component2()).getVersion()) {
                                        }
                                    }
                                }
                            }
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                    }
                    this._items.setValue(listEmptyList);
                    this._readError.setValue(false);
                    this._loaded.setValue(true);
                    return z;
                }
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        } catch (Exception unused) {
            this._readError.setValue(true);
            z = false;
        }
    }

    public static /* synthetic */ ChecklistError save$default(SavedChecklistStore savedChecklistStore, String str, int i, String str2, String str3, ChecklistSource checklistSource, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            checklistSource = null;
        }
        return savedChecklistStore.save(str, i, str2, str3, checklistSource);
    }

    public final synchronized ChecklistError save(String id, int expectedVersion, String title, String body, ChecklistSource source) {
        Object next;
        ChecklistRevision current;
        ChecklistRevision current2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        if (!load()) {
            return ChecklistError.ReadFailed;
        }
        String string = StringsKt.trim((CharSequence) title).toString();
        String string2 = StringsKt.trim((CharSequence) body).toString();
        ChecklistError checklistErrorValid = INSTANCE.valid(string, string2);
        if (checklistErrorValid != null) {
            return checklistErrorValid;
        }
        if (!StringsKt.isBlank(id) && (source == null || source.getText().length() <= 12000)) {
            Iterator<T> it = this._items.getValue().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((SavedChecklist) next).getId(), id));
            SavedChecklist savedChecklist = (SavedChecklist) next;
            if (savedChecklist == null && expectedVersion != 0) {
                return ChecklistError.Missing;
            }
            if (((savedChecklist == null || (current2 = savedChecklist.getCurrent()) == null) ? 0 : current2.getVersion()) != expectedVersion) {
                return ChecklistError.Changed;
            }
            if (savedChecklist == null && this._items.getValue().size() >= 30) {
                return ChecklistError.Full;
            }
            if (savedChecklist != null && (current = savedChecklist.getCurrent()) != null && Intrinsics.areEqual(current.getTitle(), string) && Intrinsics.areEqual(current.getBody(), string2) && Intrinsics.areEqual(current.getSource(), source)) {
                return null;
            }
            List listListOf = CollectionsKt.listOf(new ChecklistRevision(expectedVersion + 1, string, string2, this.clock.invoke().longValue(), source));
            List<ChecklistRevision> revisions = savedChecklist != null ? savedChecklist.getRevisions() : null;
            if (revisions == null) {
                revisions = CollectionsKt.emptyList();
            }
            List listListOf2 = CollectionsKt.listOf(new SavedChecklist(id, CollectionsKt.take(CollectionsKt.plus((Collection) listListOf, (Iterable) revisions), 10)));
            List<SavedChecklist> value = this._items.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (!Intrinsics.areEqual(((SavedChecklist) obj).getId(), id)) {
                    arrayList.add(obj);
                }
            }
            return commit(CollectionsKt.plus((Collection) listListOf2, (Iterable) arrayList));
        }
        return ChecklistError.TooLong;
    }

    public final synchronized ChecklistError delete(String id, int expectedVersion) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        if (!load()) {
            return ChecklistError.ReadFailed;
        }
        Iterator<T> it = this._items.getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SavedChecklist) next).getId(), id));
        SavedChecklist savedChecklist = (SavedChecklist) next;
        if (savedChecklist == null) {
            return ChecklistError.Missing;
        }
        if (savedChecklist.getCurrent().getVersion() != expectedVersion) {
            return ChecklistError.Changed;
        }
        List<SavedChecklist> value = this._items.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (!Intrinsics.areEqual(((SavedChecklist) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        return commit(arrayList);
    }

    private final ChecklistError commit(List<SavedChecklist> items) {
        ChecklistError checklistError;
        File file = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
        try {
            try {
                File parentFile = this.file.getParentFile();
                if (parentFile == null || (!parentFile.isDirectory() && !parentFile.mkdirs())) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                KeyCipher keyCipher = this.cipher;
                Json json = this.json;
                json.getSerializersModule();
                byte[] bytes = json.encodeToString(new ArrayListSerializer(SavedChecklist.INSTANCE.serializer()), items).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrEncrypt = keyCipher.encrypt(bytes);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    FileOutputStream fileOutputStream2 = fileOutputStream;
                    fileOutputStream2.write(bArrEncrypt);
                    fileOutputStream2.getFD().sync();
                    Unit unit = Unit.INSTANCE;
                    checklistError = null;
                    CloseableKt.closeFinally(fileOutputStream, null);
                    Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                    this._items.setValue(items);
                    file.delete();
                    return checklistError;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Exception unused) {
                checklistError = ChecklistError.SaveFailed;
            }
        } catch (Throwable th3) {
            file.delete();
            throw th3;
        }
    }

    /* JADX INFO: compiled from: SavedChecklists.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/chat/SavedChecklistStore$Companion;", "", "<init>", "()V", "FILE", "", "MAX_LISTS", "", "MAX_REVISIONS", "CONTENT_MAX", "TITLE_MAX", "valid", "Lcom/wangzan101/mika/chat/ChecklistError;", TerminalActivity.EXTRA_TITLE, "body", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ChecklistError valid(String title, String body) {
            if (StringsKt.isBlank(title) || StringsKt.isBlank(body)) {
                return ChecklistError.Blank;
            }
            if (title.length() > 100 || body.length() > 12000) {
                return ChecklistError.TooLong;
            }
            return null;
        }
    }
}
