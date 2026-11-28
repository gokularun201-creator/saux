package com.wangzan101.mika.task;

import com.wangzan101.mika.core.run.ChildPhase;
import com.wangzan101.mika.core.run.ChildRecord;
import com.wangzan101.mika.core.run.ChildRunStore;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: FileChildRunStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\bH\u0016J\u0013\u0010\u0010\u001a\r\u0012\t\u0012\u00070\t¢\u0006\u0002\b\u00120\u0011H\u0016J\b\u0010\u0013\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/task/FileChildRunStore;", "Lcom/wangzan101/mika/core/run/ChildRunStore;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "records", "Ljava/util/LinkedHashMap;", "", "Lcom/wangzan101/mika/core/run/ChildRecord;", "Lkotlin/collections/LinkedHashMap;", "save", "", "record", "get", "id", McpCategory.ALL, "", "Lkotlin/jvm/internal/EnhancedNullability;", "persist", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileChildRunStore implements ChildRunStore {
    public static final int $stable = 8;
    private final File file;
    private final LinkedHashMap<String, ChildRecord> records;

    public FileChildRunStore(File file) throws IOException {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.records = new LinkedHashMap<>();
        if (file.isFile()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                FileChildRunStore fileChildRunStore = this;
                Json.Companion companion2 = Json.INSTANCE;
                String text$default = FilesKt.readText$default(this.file, null, 1, null);
                companion2.getSerializersModule();
                objM9749constructorimpl = Result.m9749constructorimpl((List) companion2.decodeFromString(new ArrayListSerializer(ChildRecord.INSTANCE.serializer()), text$default));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9756isSuccessimpl(objM9749constructorimpl)) {
                List<ChildRecord> list = (List) objM9749constructorimpl;
                for (ChildRecord childRecordCopy$default : list) {
                    LinkedHashMap<String, ChildRecord> linkedHashMap = this.records;
                    String id = childRecordCopy$default.getId();
                    if (childRecordCopy$default.getPhase() == ChildPhase.Running) {
                        childRecordCopy$default = ChildRecord.copy$default(childRecordCopy$default, null, null, ChildPhase.Unknown, null, 0L, null, 59, null);
                    }
                    linkedHashMap.put(id, childRecordCopy$default);
                }
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((ChildRecord) it.next()).getPhase() == ChildPhase.Running) {
                            persist();
                            break;
                        }
                    }
                }
            }
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                FilesKt.copyTo$default(this.file, new File(this.file.getParentFile(), this.file.getName() + ".corrupt"), true, 0, 4, null);
            }
        }
    }

    @Override // com.wangzan101.mika.core.run.ChildRunStore
    public synchronized void save(ChildRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.records.put(record.getId(), record);
        persist();
    }

    @Override // com.wangzan101.mika.core.run.ChildRunStore
    public synchronized ChildRecord get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.records.get(id);
    }

    @Override // com.wangzan101.mika.core.run.ChildRunStore
    public synchronized List<ChildRecord> all() {
        Collection<ChildRecord> collectionValues;
        collectionValues = this.records.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }

    private final void persist() throws IOException {
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            FileOutputStream fileOutputStream2 = fileOutputStream;
            Json.Companion companion = Json.INSTANCE;
            Collection<ChildRecord> collectionValues = this.records.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            List list = CollectionsKt.toList(collectionValues);
            companion.getSerializersModule();
            byte[] bytes = companion.encodeToString(new ArrayListSerializer(ChildRecord.INSTANCE.serializer()), list).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStream2.write(bytes);
            fileOutputStream2.getFD().sync();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
            if (!file.renameTo(this.file)) {
                throw new IllegalStateException("child run store rename failed".toString());
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }
}
