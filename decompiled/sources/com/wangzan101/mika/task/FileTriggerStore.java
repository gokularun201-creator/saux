package com.wangzan101.mika.task;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.trigger.MemoryTriggerStore;
import com.wangzan101.mika.core.trigger.TriggerDefinition;
import com.wangzan101.mika.core.trigger.TriggerSnapshot;
import com.wangzan101.mika.core.trigger.TriggerStore;
import com.wangzan101.mika.core.trigger.TriggerWindow;
import com.wangzan101.mika.core.trigger.TriggerWindowState;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: FileTriggerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001.B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0013\u0010\u0015\u001a\r\u0012\t\u0012\u00070\u000e¢\u0006\u0002\b\u00170\u0016H\u0016J\u0013\u0010\u0018\u001a\r\u0012\t\u0012\u00070\u0019¢\u0006\u0002\b\u00170\u0016H\u0016J*\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00162\u0006\u0010\u001b\u001a\u00020\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100\u001eH\u0016J\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\"\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010%\u001a\u00020\fH\u0016J\b\u0010&\u001a\u00020\bH\u0002J\b\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020\fH\u0002J\u0018\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020-H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/task/FileTriggerStore;", "Lcom/wangzan101/mika/core/trigger/TriggerStore;", "file", "Ljava/io/File;", "conditionFile", "<init>", "(Ljava/io/File;Ljava/io/File;)V", "committed", "Lcom/wangzan101/mika/task/FileTriggerStore$Committed;", "memory", "Lcom/wangzan101/mika/core/trigger/MemoryTriggerStore;", "upsert", "", "trigger", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "edit", "", "remove", "id", "", "get", McpCategory.ALL, "", "Lkotlin/jvm/internal/EnhancedNullability;", "windows", "Lcom/wangzan101/mika/core/trigger/TriggerWindow;", "claimDue", "nowMs", "", "eligible", "Lkotlin/Function1;", "claimNow", "mark", "key", "state", "Lcom/wangzan101/mika/core/trigger/TriggerWindowState;", HelperHandoff.KEY_REASON, "retireDeliveredOneShots", "load", "readConditionSnapshot", "Lcom/wangzan101/mika/task/ConditionPlanSnapshot;", "save", "writeAtomic", "target", "bytes", "", "Committed", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileTriggerStore implements TriggerStore {
    public static final int $stable = 8;
    private Committed committed;
    private final File conditionFile;
    private final File file;
    private MemoryTriggerStore memory;

    public FileTriggerStore(File file, File conditionFile) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(conditionFile, "conditionFile");
        this.file = file;
        this.conditionFile = conditionFile;
        this.committed = load();
        this.memory = new MemoryTriggerStore(this.committed.getSnapshot());
    }

    public /* synthetic */ FileTriggerStore(File file, File file2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            file2 = new File(file.getParentFile(), file.getName() + ".conditions");
        }
        this(file, file2);
    }

    /* JADX INFO: compiled from: FileTriggerStore.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/task/FileTriggerStore$Committed;", "", "primaryHash", "", "snapshot", "Lcom/wangzan101/mika/core/trigger/TriggerSnapshot;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/trigger/TriggerSnapshot;)V", "getPrimaryHash", "()Ljava/lang/String;", "getSnapshot", "()Lcom/wangzan101/mika/core/trigger/TriggerSnapshot;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Committed {
        private final String primaryHash;
        private final TriggerSnapshot snapshot;

        public static /* synthetic */ Committed copy$default(Committed committed, String str, TriggerSnapshot triggerSnapshot, int i, Object obj) {
            if ((i & 1) != 0) {
                str = committed.primaryHash;
            }
            if ((i & 2) != 0) {
                triggerSnapshot = committed.snapshot;
            }
            return committed.copy(str, triggerSnapshot);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrimaryHash() {
            return this.primaryHash;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TriggerSnapshot getSnapshot() {
            return this.snapshot;
        }

        public final Committed copy(String primaryHash, TriggerSnapshot snapshot) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            return new Committed(primaryHash, snapshot);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Committed)) {
                return false;
            }
            Committed committed = (Committed) other;
            return Intrinsics.areEqual(this.primaryHash, committed.primaryHash) && Intrinsics.areEqual(this.snapshot, committed.snapshot);
        }

        public int hashCode() {
            String str = this.primaryHash;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.snapshot.hashCode();
        }

        public String toString() {
            return "Committed(primaryHash=" + this.primaryHash + ", snapshot=" + this.snapshot + ")";
        }

        public Committed(String str, TriggerSnapshot snapshot) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            this.primaryHash = str;
            this.snapshot = snapshot;
        }

        public final String getPrimaryHash() {
            return this.primaryHash;
        }

        public final TriggerSnapshot getSnapshot() {
            return this.snapshot;
        }
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized void upsert(TriggerDefinition trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.memory.upsert(trigger);
        save();
    }

    public final synchronized boolean edit(TriggerDefinition trigger) {
        boolean zEdit;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        zEdit = this.memory.edit(trigger);
        if (zEdit) {
            save();
        }
        return zEdit;
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized void remove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.memory.remove(id);
        save();
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized TriggerDefinition get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.memory.get(id);
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized List<TriggerDefinition> all() {
        return this.memory.all();
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized List<TriggerWindow> windows() {
        return this.memory.windows();
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized List<TriggerWindow> claimDue(long nowMs, Function1<? super TriggerDefinition, Boolean> eligible) {
        List<TriggerWindow> listClaimDue;
        Intrinsics.checkNotNullParameter(eligible, "eligible");
        listClaimDue = this.memory.claimDue(nowMs, eligible);
        if (!listClaimDue.isEmpty()) {
            save();
        }
        return listClaimDue;
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized TriggerWindow claimNow(String id, long nowMs) {
        TriggerWindow triggerWindowClaimNow;
        Intrinsics.checkNotNullParameter(id, "id");
        triggerWindowClaimNow = this.memory.claimNow(id, nowMs);
        if (triggerWindowClaimNow != null) {
            save();
        } else {
            triggerWindowClaimNow = null;
        }
        return triggerWindowClaimNow;
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized boolean mark(String key, TriggerWindowState state, String reason) {
        boolean zMark;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(state, "state");
        zMark = this.memory.mark(key, state, reason);
        if (zMark) {
            save();
        }
        return zMark;
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized void retireDeliveredOneShots() {
        this.memory.retireDeliveredOneShots();
        save();
    }

    private final Committed load() {
        Committed committed = new Committed(null, new TriggerSnapshot(CollectionsKt.emptyList(), CollectionsKt.emptyList()));
        if (!this.file.isFile()) {
            return committed;
        }
        try {
            byte[] bytes = FilesKt.readBytes(this.file);
            Json.Companion companion = Json.INSTANCE;
            String str = new String(bytes, Charsets.UTF_8);
            companion.getSerializersModule();
            TriggerSnapshot triggerSnapshot = (TriggerSnapshot) companion.decodeFromString(TriggerSnapshot.INSTANCE.serializer(), str);
            String strSha256 = FileTriggerStoreKt.sha256(bytes);
            Map<String, ConditionPlanState> mapForPrimary = readConditionSnapshot().forPrimary(strSha256);
            List<TriggerDefinition> triggers = triggerSnapshot.getTriggers();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(triggers, 10));
            for (TriggerDefinition triggerDefinition : triggers) {
                arrayList.add(FileTriggerStoreKt.withConditionState(triggerDefinition, mapForPrimary.get(triggerDefinition.getId())));
            }
            return new Committed(strSha256, TriggerSnapshot.copy$default(triggerSnapshot, arrayList, null, 2, null));
        } catch (Exception unused) {
            FilesKt.copyTo$default(this.file, new File(this.file.getParentFile(), this.file.getName() + ".corrupt"), true, 0, 4, null);
            return committed;
        }
    }

    private final ConditionPlanSnapshot readConditionSnapshot() {
        Object objM9749constructorimpl;
        if (!this.conditionFile.isFile()) {
            return new ConditionPlanSnapshot((Map) null, (String) null, (ConditionPlanVersion) null, 7, (DefaultConstructorMarker) null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            FileTriggerStore fileTriggerStore = this;
            Json json = FileTriggerStoreKt.CONDITION_JSON;
            String text$default = FilesKt.readText$default(this.conditionFile, null, 1, null);
            json.getSerializersModule();
            objM9749constructorimpl = Result.m9749constructorimpl((ConditionPlanSnapshot) json.decodeFromString(ConditionPlanSnapshot.INSTANCE.serializer(), text$default));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            FilesKt.copyTo$default(this.conditionFile, new File(this.conditionFile.getParentFile(), this.conditionFile.getName() + ".corrupt"), true, 0, 4, null);
            objM9749constructorimpl = new ConditionPlanSnapshot((Map) null, (String) null, (ConditionPlanVersion) null, 7, (DefaultConstructorMarker) null);
        }
        return (ConditionPlanSnapshot) objM9749constructorimpl;
    }

    private final void save() throws Exception {
        TriggerSnapshot triggerSnapshotSnapshot = this.memory.snapshot();
        try {
            Json.Companion companion = Json.INSTANCE;
            List<TriggerDefinition> triggers = triggerSnapshotSnapshot.getTriggers();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(triggers, 10));
            Iterator<T> it = triggers.iterator();
            while (it.hasNext()) {
                arrayList.add(FileTriggerStoreKt.legacy((TriggerDefinition) it.next()));
            }
            ConditionPlanVersion conditionPlanVersion = null;
            TriggerSnapshot triggerSnapshotCopy$default = TriggerSnapshot.copy$default(triggerSnapshotSnapshot, arrayList, null, 2, null);
            companion.getSerializersModule();
            byte[] bytes = companion.encodeToString(TriggerSnapshot.INSTANCE.serializer(), triggerSnapshotCopy$default).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strSha256 = FileTriggerStoreKt.sha256(bytes);
            String primaryHash = this.committed.getPrimaryHash();
            if (primaryHash != null) {
                if (Intrinsics.areEqual(primaryHash, strSha256)) {
                    primaryHash = null;
                }
                if (primaryHash != null) {
                    conditionPlanVersion = new ConditionPlanVersion(primaryHash, FileTriggerStoreKt.conditionStates(this.committed.getSnapshot()));
                }
            }
            ConditionPlanSnapshot conditionPlanSnapshot = new ConditionPlanSnapshot(FileTriggerStoreKt.conditionStates(triggerSnapshotSnapshot), strSha256, conditionPlanVersion);
            File file = this.conditionFile;
            Json json = FileTriggerStoreKt.CONDITION_JSON;
            json.getSerializersModule();
            byte[] bytes2 = json.encodeToString(ConditionPlanSnapshot.INSTANCE.serializer(), conditionPlanSnapshot).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            writeAtomic(file, bytes2);
            if (!Intrinsics.areEqual(this.committed.getPrimaryHash(), strSha256)) {
                writeAtomic(this.file, bytes);
            }
            this.committed = new Committed(strSha256, triggerSnapshotSnapshot);
        } catch (Exception e) {
            this.memory = new MemoryTriggerStore(this.committed.getSnapshot());
            throw e;
        }
    }

    private final void writeAtomic(File target, byte[] bytes) throws IOException {
        File parentFile = target.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = new File(target.getParentFile(), target.getName() + ".tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            FileOutputStream fileOutputStream2 = fileOutputStream;
            fileOutputStream2.write(bytes);
            fileOutputStream2.getFD().sync();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
            Files.move(file.toPath(), target.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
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
