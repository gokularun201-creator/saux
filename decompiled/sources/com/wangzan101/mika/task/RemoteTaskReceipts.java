package com.wangzan101.mika.task;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.core.agent.FailKind;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.remote.RemoteOwnership;
import com.wangzan101.mika.core.remote.RemoteSteer;
import com.wangzan101.mika.core.remote.RemoteTask;
import com.wangzan101.mika.core.remote.RemoteTaskError;
import com.wangzan101.mika.core.remote.RemoteTaskPage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: RemoteTaskReceipts.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 E2\u00020\u0001:\u0002DEB3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0002J\f\u0010\u001b\u001a\u00020\u001c*\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\bH\u0002J\u0012\u0010 \u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u0005J@\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005J,\u0010*\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0005J \u0010+\u001a\b\u0012\u0004\u0012\u00020%0\u00172\u0006\u0010,\u001a\u00020\n2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005J \u0010-\u001a\u00020.2\u0006\u0010,\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\u0005J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005J\"\u00103\u001a\u00020\u000e2\u0006\u00104\u001a\u00020%2\u0006\u00105\u001a\u0002012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0005J\u001c\u00106\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u00052\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010&\u001a\u00020\u0005J\u000e\u00108\u001a\u0002012\u0006\u0010&\u001a\u00020\u0005J:\u00109\u001a\u0002012\u0006\u0010&\u001a\u00020\u00052\u0006\u0010:\u001a\u00020;2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\u00172\b\b\u0002\u0010>\u001a\u0002012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u0005J\u000e\u0010@\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u0005J\u001c\u0010?\u001a\u0004\u0018\u00010\u00052\u0006\u0010A\u001a\u00020\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005J\u001c\u0010B\u001a\u0004\u0018\u00010\u00052\u0006\u0010?\u001a\u00020\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005J\u0016\u0010C\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u0005R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/wangzan101/mika/task/RemoteTaskReceipts;", "Landroid/database/sqlite/SQLiteOpenHelper;", "context", "Landroid/content/Context;", "name", "", "clock", "Lkotlin/Function0;", "", "keep", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;I)V", "onCreate", "", "db", "Landroid/database/sqlite/SQLiteDatabase;", "onUpgrade", "oldVersion", "newVersion", "json", "Lkotlinx/serialization/json/Json;", "decodeFiles", "", "Lcom/wangzan101/mika/chat/SharedFile;", "text", "columns", "entry", "Lcom/wangzan101/mika/task/RemoteTaskReceipts$Entry;", "Landroid/database/Cursor;", "prune", MainScreenWatch.KEY_NOW, "claimLegacy", "owner", "migrateUsbOwner", "previousOwner", "find", "Lcom/wangzan101/mika/core/remote/RemoteTask;", "id", TaskService.EXTRA_GOAL, "requestedChat", "fileRequest", "findFileRequest", "recent", "limit", "page", "Lcom/wangzan101/mika/core/remote/RemoteTaskPage;", "before", "conversationAvailable", "", TaskService.EXTRA_CONVERSATION, "insert", "task", "newChat", "saveFiles", "files", "claimStart", RunFacts.LEGACY_FINISH, "state", "Lcom/wangzan101/mika/core/agent/TaskState$Terminal;", "steers", "Lcom/wangzan101/mika/core/remote/RemoteSteer;", "onlyUnclaimed", "runId", "forget", "taskId", "taskIdForRun", "rememberRun", "Entry", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteTaskReceipts extends SQLiteOpenHelper {
    public static final int KEEP = 1000;
    public static final long KEEP_MS = 2592000000L;
    private final Function0<Long> clock;
    private final String columns;
    private final Json json;
    private final int keep;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RemoteTaskReceipts$1, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteTaskReceipts.kt */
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

    public /* synthetic */ RemoteTaskReceipts(Context context, String str, AnonymousClass1 anonymousClass1, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? "remote-tasks.db" : str, (i2 & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i2 & 8) != 0 ? 1000 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteTaskReceipts(Context context, String name, Function0<Long> clock, int i) {
        super(context, name, (SQLiteDatabase.CursorFactory) null, 2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = clock;
        this.keep = i;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.task.RemoteTaskReceipts$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RemoteTaskReceipts.json$lambda$1((JsonBuilder) obj);
            }
        }, 1, null);
        this.columns = "id, conversation, goal, started, result, steers, new_chat, run_id, files, owner, rowid, file_request";
        getWritableDatabase().execSQL("UPDATE receipts SET result=? WHERE result IS NULL AND goal IS NOT NULL", new String[]{RemoteTaskRecord.encode$default(RemoteTaskRecord.INSTANCE, new TaskState.Failed("The phone process stopped before this task finished.", FailKind.Interrupted, null, 4, null), null, 2, null)});
        prune(clock.invoke().longValue());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        db.execSQL("CREATE TABLE receipts (\n            id TEXT PRIMARY KEY NOT NULL, conversation TEXT, goal TEXT, started INTEGER NOT NULL,\n            new_chat INTEGER NOT NULL, claimed INTEGER NOT NULL DEFAULT 0, result TEXT, steers TEXT,\n            file_request TEXT, files TEXT, run_id TEXT, owner TEXT)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Intrinsics.checkNotNullParameter(db, "db");
        if (oldVersion != 1 || newVersion != 2) {
            throw new IllegalArgumentException(("Unknown remote task receipt schema " + oldVersion + " -> " + newVersion).toString());
        }
        db.execSQL("ALTER TABLE receipts ADD COLUMN file_request TEXT");
        db.execSQL("ALTER TABLE receipts ADD COLUMN files TEXT");
        db.execSQL("ALTER TABLE receipts ADD COLUMN run_id TEXT");
        db.execSQL("ALTER TABLE receipts ADD COLUMN owner TEXT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$1(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    private final List<SharedFile> decodeFiles(String text) {
        Object objM9749constructorimpl;
        List<SharedFile> list = null;
        if (text != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                RemoteTaskReceipts remoteTaskReceipts = this;
                Json json = this.json;
                json.getSerializersModule();
                objM9749constructorimpl = Result.m9749constructorimpl((List) json.decodeFromString(new ArrayListSerializer(SharedFile.INSTANCE.serializer()), text));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            list = (List) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        }
        return list == null ? CollectionsKt.emptyList() : list;
    }

    /* JADX INFO: compiled from: RemoteTaskReceipts.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/task/RemoteTaskReceipts$Entry;", "", "task", "Lcom/wangzan101/mika/core/remote/RemoteTask;", "newChat", "", "fileRequest", "", "rowId", "", "<init>", "(Lcom/wangzan101/mika/core/remote/RemoteTask;ZLjava/lang/String;J)V", "getTask", "()Lcom/wangzan101/mika/core/remote/RemoteTask;", "getNewChat", "()Z", "getFileRequest", "()Ljava/lang/String;", "getRowId", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Entry {
        private final String fileRequest;
        private final boolean newChat;
        private final long rowId;
        private final RemoteTask task;

        public static /* synthetic */ Entry copy$default(Entry entry, RemoteTask remoteTask, boolean z, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                remoteTask = entry.task;
            }
            if ((i & 2) != 0) {
                z = entry.newChat;
            }
            boolean z2 = z;
            if ((i & 4) != 0) {
                str = entry.fileRequest;
            }
            String str2 = str;
            if ((i & 8) != 0) {
                j = entry.rowId;
            }
            return entry.copy(remoteTask, z2, str2, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RemoteTask getTask() {
            return this.task;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getNewChat() {
            return this.newChat;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFileRequest() {
            return this.fileRequest;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getRowId() {
            return this.rowId;
        }

        public final Entry copy(RemoteTask task, boolean newChat, String fileRequest, long rowId) {
            Intrinsics.checkNotNullParameter(task, "task");
            return new Entry(task, newChat, fileRequest, rowId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.task, entry.task) && this.newChat == entry.newChat && Intrinsics.areEqual(this.fileRequest, entry.fileRequest) && this.rowId == entry.rowId;
        }

        public int hashCode() {
            int iHashCode = ((this.task.hashCode() * 31) + Boolean.hashCode(this.newChat)) * 31;
            String str = this.fileRequest;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.rowId);
        }

        public String toString() {
            return "Entry(task=" + this.task + ", newChat=" + this.newChat + ", fileRequest=" + this.fileRequest + ", rowId=" + this.rowId + ")";
        }

        public Entry(RemoteTask task, boolean z, String str, long j) {
            Intrinsics.checkNotNullParameter(task, "task");
            this.task = task;
            this.newChat = z;
            this.fileRequest = str;
            this.rowId = j;
        }

        public final String getFileRequest() {
            return this.fileRequest;
        }

        public final boolean getNewChat() {
            return this.newChat;
        }

        public final long getRowId() {
            return this.rowId;
        }

        public final RemoteTask getTask() {
            return this.task;
        }
    }

    private final Entry entry(Cursor cursor) throws RemoteTaskError.General {
        String runId;
        if (cursor.isNull(2)) {
            throw new RemoteTaskError.General(RemoteTaskError.Code.GONE, "This task's conversation was deleted.");
        }
        String string = cursor.getString(4);
        RemoteTaskRecord.Result resultDecode = string != null ? RemoteTaskRecord.INSTANCE.decode(string) : null;
        String string2 = cursor.getString(0);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = cursor.getString(1);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = cursor.getString(2);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        long j = cursor.getLong(3);
        TaskState.Terminal state = resultDecode != null ? resultDecode.getState() : null;
        String string5 = cursor.getString(5);
        List<RemoteSteer> listDecodeSteers = string5 != null ? RemoteTaskRecord.INSTANCE.decodeSteers(string5) : null;
        if (listDecodeSteers == null) {
            listDecodeSteers = CollectionsKt.emptyList();
        }
        List<RemoteSteer> list = listDecodeSteers;
        String string6 = cursor.getString(7);
        if (string6 == null) {
            runId = resultDecode != null ? resultDecode.getRunId() : null;
        } else {
            runId = string6;
        }
        List<SharedFile> listDecodeFiles = decodeFiles(cursor.getString(8));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDecodeFiles, 10));
        Iterator<T> it = listDecodeFiles.iterator();
        while (it.hasNext()) {
            arrayList.add(PhoneTaskFilesKt.remoteFile((SharedFile) it.next()));
        }
        return new Entry(new RemoteTask(string2, string3, string4, j, state, list, runId, arrayList, cursor.getString(9)), cursor.getInt(6) != 0, cursor.getString(11), cursor.getLong(10));
    }

    private final void prune(long now) {
        getWritableDatabase().execSQL("DELETE FROM receipts WHERE (result IS NOT NULL OR goal IS NULL) AND\n            (started < ? OR rowid <= (SELECT rowid FROM receipts ORDER BY rowid DESC LIMIT 1 OFFSET ?))", new Object[]{Long.valueOf(now - KEEP_MS), Integer.valueOf(this.keep)});
    }

    private final void claimLegacy(String owner) {
        if (owner != null) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("owner", owner);
            Unit unit = Unit.INSTANCE;
            writableDatabase.update("receipts", contentValues, "owner IS NULL", null);
        }
    }

    public final void migrateUsbOwner(String previousOwner) {
        Intrinsics.checkNotNullParameter(previousOwner, "previousOwner");
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("owner", RemoteOwnership.USB);
        Unit unit = Unit.INSTANCE;
        writableDatabase.update("receipts", contentValues, "owner=?", new String[]{previousOwner});
    }

    public final RemoteTask find(String id, String goal, String requestedChat, String fileRequest, String owner) throws IOException {
        RemoteTask task;
        Intrinsics.checkNotNullParameter(id, "id");
        claimLegacy(owner);
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT " + this.columns + " FROM receipts WHERE " + (owner == null ? "id=?" : "id=? AND owner=?"), owner == null ? new String[]{id} : new String[]{id, owner});
        try {
            Cursor cursor = cursorRawQuery;
            if (cursor.moveToFirst()) {
                Intrinsics.checkNotNull(cursor);
                Entry entry = entry(cursor);
                task = entry.getTask();
                String conversation = entry.getNewChat() ? null : task.getConversation();
                if ((goal != null && !Intrinsics.areEqual(goal, task.getGoal())) || (((goal != null || fileRequest != null) && !Intrinsics.areEqual(requestedChat, conversation)) || (fileRequest != null && !Intrinsics.areEqual(fileRequest, entry.getFileRequest())))) {
                    throw new RemoteTaskError.General(RemoteTaskError.Code.CONFLICT, "This request_id was already used for a different task.");
                }
            } else {
                task = null;
            }
            CloseableKt.closeFinally(cursorRawQuery, null);
            return task;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    public final RemoteTask findFileRequest(String id, String requestedChat, String fileRequest, String owner) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(fileRequest, "fileRequest");
        return find(id, null, requestedChat, fileRequest, owner);
    }

    public static /* synthetic */ List recent$default(RemoteTaskReceipts remoteTaskReceipts, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        return remoteTaskReceipts.recent(i, str);
    }

    public final List<RemoteTask> recent(int limit, String owner) throws IOException {
        claimLegacy(owner);
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT " + this.columns + " FROM receipts WHERE " + (owner == null ? "goal IS NOT NULL" : "goal IS NOT NULL AND owner=?") + " ORDER BY rowid DESC LIMIT ?", owner == null ? new String[]{String.valueOf(limit)} : new String[]{owner, String.valueOf(limit)});
        try {
            Cursor cursor = cursorRawQuery;
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            while (cursor.moveToNext()) {
                Intrinsics.checkNotNull(cursor);
                listCreateListBuilder.add(entry(cursor).getTask());
            }
            List<RemoteTask> listBuild = CollectionsKt.build(listCreateListBuilder);
            CloseableKt.closeFinally(cursorRawQuery, null);
            return listBuild;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    public final RemoteTaskPage page(int limit, String before, String owner) throws IOException, RemoteTaskError.General {
        Long longOrNull;
        Cursor cursorRawQuery;
        Intrinsics.checkNotNullParameter(owner, "owner");
        claimLegacy(owner);
        if (before == null || (longOrNull = StringsKt.toLongOrNull(before)) == null || longOrNull.longValue() <= 0) {
            longOrNull = null;
        }
        if (before != null && longOrNull == null) {
            throw new RemoteTaskError.General(RemoteTaskError.Code.INVALID_ARGUMENT, "Invalid pagination cursor");
        }
        if (longOrNull == null) {
            cursorRawQuery = getReadableDatabase().rawQuery("SELECT " + this.columns + " FROM receipts WHERE goal IS NOT NULL AND owner=? ORDER BY rowid DESC LIMIT ?", new String[]{owner, String.valueOf(limit + 1)});
        } else {
            cursorRawQuery = getReadableDatabase().rawQuery("SELECT " + this.columns + " FROM receipts WHERE goal IS NOT NULL AND owner=? AND rowid<? ORDER BY rowid DESC LIMIT ?", new String[]{owner, longOrNull.toString(), String.valueOf(limit + 1)});
        }
        Intrinsics.checkNotNull(cursorRawQuery);
        Cursor cursor = cursorRawQuery;
        try {
            Cursor cursor2 = cursor;
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            while (cursor2.moveToNext()) {
                listCreateListBuilder.add(entry(cursor2));
            }
            List listBuild = CollectionsKt.build(listCreateListBuilder);
            CloseableKt.closeFinally(cursor, null);
            List listTake = CollectionsKt.take(listBuild, limit);
            List list = listTake;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Entry) it.next()).getTask());
            }
            return new RemoteTaskPage(arrayList, listBuild.size() > limit ? String.valueOf(((Entry) CollectionsKt.last(listTake)).getRowId()) : null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursor, th);
                throw th2;
            }
        }
    }

    public final boolean conversationAvailable(String conversation, String owner) throws IOException {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(owner, "owner");
        claimLegacy(owner);
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT 1 FROM receipts WHERE conversation=? AND goal IS NOT NULL AND owner<>? LIMIT 1", new String[]{conversation, owner});
        try {
            boolean zMoveToFirst = true ^ cursorRawQuery.moveToFirst();
            CloseableKt.closeFinally(cursorRawQuery, null);
            return zMoveToFirst;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ void insert$default(RemoteTaskReceipts remoteTaskReceipts, RemoteTask remoteTask, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        remoteTaskReceipts.insert(remoteTask, z, str);
    }

    public final void insert(RemoteTask task, boolean newChat, String fileRequest) {
        Intrinsics.checkNotNullParameter(task, "task");
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", task.getId());
        contentValues.put(TaskService.EXTRA_CONVERSATION, task.getConversation());
        contentValues.put(TaskService.EXTRA_GOAL, task.getGoal());
        contentValues.put("started", Long.valueOf(task.getCreatedAtMs()));
        contentValues.put("new_chat", Boolean.valueOf(newChat));
        contentValues.put("file_request", fileRequest);
        contentValues.put("owner", task.getOwner());
        Unit unit = Unit.INSTANCE;
        writableDatabase.insertOrThrow("receipts", null, contentValues);
        prune(this.clock.invoke().longValue());
    }

    public final void saveFiles(String id, List<SharedFile> files) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(files, "files");
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("files", this.json.encodeToString(BuiltinSerializersKt.ListSerializer(SharedFile.INSTANCE.serializer()), files));
        Unit unit = Unit.INSTANCE;
        writableDatabase.update("receipts", contentValues, "id=? AND goal IS NOT NULL", new String[]{id});
    }

    public final List<SharedFile> files(String id) throws IOException {
        Intrinsics.checkNotNullParameter(id, "id");
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT files FROM receipts WHERE id=? AND goal IS NOT NULL", new String[]{id});
        try {
            Cursor cursor = cursorRawQuery;
            List<SharedFile> listDecodeFiles = cursor.moveToFirst() ? decodeFiles(cursor.getString(0)) : CollectionsKt.emptyList();
            CloseableKt.closeFinally(cursorRawQuery, null);
            return listDecodeFiles;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    public final boolean claimStart(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("claimed", (Integer) 1);
        Unit unit = Unit.INSTANCE;
        return writableDatabase.update("receipts", contentValues, "id=? AND goal IS NOT NULL AND result IS NULL AND claimed=0", new String[]{id}) == 1;
    }

    public static /* synthetic */ boolean finish$default(RemoteTaskReceipts remoteTaskReceipts, String str, TaskState.Terminal terminal, List list, boolean z, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            str2 = null;
        }
        return remoteTaskReceipts.finish(str, terminal, list, z2, str2);
    }

    public final boolean finish(String id, TaskState.Terminal state, List<RemoteSteer> steers, boolean onlyUnclaimed, String runId) {
        TaskState.Succeeded state2 = state;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(state2, "state");
        Intrinsics.checkNotNullParameter(steers, "steers");
        String strConcat = "id=? AND goal IS NOT NULL AND result IS NULL".concat(onlyUnclaimed ? " AND claimed=0" : "");
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        if (state2 instanceof TaskState.Succeeded) {
            state2 = TaskState.Succeeded.copy$default((TaskState.Succeeded) state2, null, false, null, CollectionsKt.emptyList(), null, false, 55, null);
        }
        contentValues.put("result", RemoteTaskRecord.INSTANCE.encode(state2, runId));
        if (runId != null) {
            contentValues.put("run_id", runId);
        }
        if (!steers.isEmpty()) {
            contentValues.put("steers", RemoteTaskRecord.INSTANCE.encodeSteers(steers));
        }
        Unit unit = Unit.INSTANCE;
        return writableDatabase.update("receipts", contentValues, strConcat, new String[]{id}) == 1;
    }

    public final void forget(String conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        getWritableDatabase().execSQL("UPDATE receipts SET conversation=NULL, goal=NULL, result=NULL, steers=NULL,\n            claimed=0, new_chat=0, run_id=NULL, files=NULL, file_request=NULL WHERE conversation=?", new String[]{conversation});
    }

    public static /* synthetic */ String runId$default(RemoteTaskReceipts remoteTaskReceipts, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return remoteTaskReceipts.runId(str, str2);
    }

    public final String runId(String taskId, String owner) throws IOException {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        claimLegacy(owner);
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT run_id FROM receipts WHERE ".concat(owner == null ? "id=? AND goal IS NOT NULL" : "id=? AND goal IS NOT NULL AND owner=?"), owner == null ? new String[]{taskId} : new String[]{taskId, owner});
        try {
            Cursor cursor = cursorRawQuery;
            String string = (!cursor.moveToFirst() || cursor.isNull(0)) ? null : cursor.getString(0);
            CloseableKt.closeFinally(cursorRawQuery, null);
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ String taskIdForRun$default(RemoteTaskReceipts remoteTaskReceipts, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return remoteTaskReceipts.taskIdForRun(str, str2);
    }

    public final String taskIdForRun(String runId, String owner) throws IOException {
        Intrinsics.checkNotNullParameter(runId, "runId");
        claimLegacy(owner);
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT id FROM receipts WHERE ".concat(owner == null ? "run_id=? AND goal IS NOT NULL" : "run_id=? AND goal IS NOT NULL AND owner=?"), owner == null ? new String[]{runId} : new String[]{runId, owner});
        try {
            Cursor cursor = cursorRawQuery;
            String string = cursor.moveToFirst() ? cursor.getString(0) : null;
            CloseableKt.closeFinally(cursorRawQuery, null);
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    public final void rememberRun(String taskId, String runId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(runId, "runId");
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("run_id", runId);
        Unit unit = Unit.INSTANCE;
        writableDatabase.update("receipts", contentValues, "id=? AND goal IS NOT NULL", new String[]{taskId});
    }
}
