package com.wangzan101.mika.personal;

import android.util.AtomicFile;
import com.wangzan101.mika.core.personal.PersonalAgentKt;
import com.wangzan101.mika.core.personal.PersonalMessage;
import com.wangzan101.mika.core.personal.PersonalState;
import com.wangzan101.mika.core.personal.PersonalStore;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: PersonalRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0014H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/personal/FilePersonalStore;", "Lcom/wangzan101/mika/core/personal/PersonalStore;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "atomic", "Landroid/util/AtomicFile;", "json", "Lkotlinx/serialization/json/Json;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/personal/PersonalState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "update", "", "change", "Lkotlin/Function1;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FilePersonalStore implements PersonalStore {
    public static final int $stable = 8;
    private final MutableStateFlow<PersonalState> _state;
    private final AtomicFile atomic;
    private final Json json;
    private final StateFlow<PersonalState> state;

    /* JADX WARN: Code duplicated, block: B:10:0x007a A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:7:0x0056, B:9:0x0077, B:11:0x0082, B:13:0x008d, B:20:0x009e, B:21:0x00a1, B:10:0x007a, B:12:0x0084, B:17:0x009b), top: B:31:0x0056, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0077 A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:7:0x0056, B:9:0x0077, B:11:0x0082, B:13:0x008d, B:20:0x009e, B:21:0x00a1, B:10:0x007a, B:12:0x0084, B:17:0x009b), top: B:31:0x0056, inners: #1, #2 }] */
    public FilePersonalStore(File file) {
        Object objM9749constructorimpl;
        PersonalState personalState;
        Reader inputStreamReader;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        Intrinsics.checkNotNullParameter(file, "file");
        this.atomic = new AtomicFile(file);
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.personal.FilePersonalStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FilePersonalStore.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        if (file.exists()) {
            Result.Companion companion = Result.INSTANCE;
            FilePersonalStore filePersonalStore = this;
            Json json = this.json;
            FileInputStream fileInputStreamOpenRead = this.atomic.openRead();
            Intrinsics.checkNotNullExpressionValue(fileInputStreamOpenRead, "openRead(...)");
            inputStreamReader = new InputStreamReader(fileInputStreamOpenRead, Charsets.UTF_8);
            if (inputStreamReader instanceof BufferedReader) {
                bufferedReader = (BufferedReader) inputStreamReader;
            } else {
                bufferedReader = new BufferedReader(inputStreamReader, 8192);
            }
            bufferedReader2 = bufferedReader;
            String text = TextStreamsKt.readText(bufferedReader2);
            CloseableKt.closeFinally(bufferedReader2, null);
            objM9749constructorimpl = Result.m9749constructorimpl(PersonalAgentKt.decodePersonalState(json, text));
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                FilesKt.copyTo$default(file, new File(file.getPath() + ".unreadable-" + System.currentTimeMillis()), false, 0, 4, null);
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                objM9749constructorimpl = new PersonalState(CollectionsKt.listOf(new PersonalMessage(string, "assistant", "历史记录暂时无法读取，原文件已保留备份。可以继续聊；请保留备份以便恢复。", System.currentTimeMillis(), (String) null, false, true, "history_unreadable", 48, (DefaultConstructorMarker) null)), (List) null, (String) null, 0, 14, (DefaultConstructorMarker) null);
            }
            personalState = (PersonalState) objM9749constructorimpl;
        } else {
            if (new File(file.getPath() + ".bak").exists()) {
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    FilePersonalStore filePersonalStore2 = this;
                    Json json2 = this.json;
                    FileInputStream fileInputStreamOpenRead2 = this.atomic.openRead();
                    Intrinsics.checkNotNullExpressionValue(fileInputStreamOpenRead2, "openRead(...)");
                    inputStreamReader = new InputStreamReader(fileInputStreamOpenRead2, Charsets.UTF_8);
                    if (inputStreamReader instanceof BufferedReader) {
                        bufferedReader = (BufferedReader) inputStreamReader;
                    } else {
                        bufferedReader = new BufferedReader(inputStreamReader, 8192);
                    }
                    bufferedReader2 = bufferedReader;
                    try {
                        String text2 = TextStreamsKt.readText(bufferedReader2);
                        CloseableKt.closeFinally(bufferedReader2, null);
                        objM9749constructorimpl = Result.m9749constructorimpl(PersonalAgentKt.decodePersonalState(json2, text2));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(bufferedReader2, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                    FilesKt.copyTo$default(file, new File(file.getPath() + ".unreadable-" + System.currentTimeMillis()), false, 0, 4, null);
                    String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    objM9749constructorimpl = new PersonalState(CollectionsKt.listOf(new PersonalMessage(string2, "assistant", "历史记录暂时无法读取，原文件已保留备份。可以继续聊；请保留备份以便恢复。", System.currentTimeMillis(), (String) null, false, true, "history_unreadable", 48, (DefaultConstructorMarker) null)), (List) null, (String) null, 0, 14, (DefaultConstructorMarker) null);
                }
                personalState = (PersonalState) objM9749constructorimpl;
            } else {
                personalState = new PersonalState((List) null, (List) null, (String) null, 0, 15, (DefaultConstructorMarker) null);
            }
        }
        MutableStateFlow<PersonalState> MutableStateFlow = StateFlowKt.MutableStateFlow(personalState);
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.personal.PersonalStore
    public StateFlow<PersonalState> getState() {
        return this.state;
    }

    @Override // com.wangzan101.mika.core.personal.PersonalStore
    public synchronized void update(Function1<? super PersonalState, PersonalState> change) {
        Intrinsics.checkNotNullParameter(change, "change");
        PersonalState personalStateInvoke = change.invoke(this._state.getValue());
        if (Intrinsics.areEqual(personalStateInvoke, this._state.getValue())) {
            return;
        }
        FileOutputStream fileOutputStreamStartWrite = this.atomic.startWrite();
        try {
            Json json = this.json;
            json.getSerializersModule();
            byte[] bytes = json.encodeToString(PersonalState.INSTANCE.serializer(), personalStateInvoke).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStreamStartWrite.write(bytes);
            this.atomic.finishWrite(fileOutputStreamStartWrite);
            this._state.setValue(personalStateInvoke);
        } catch (Exception e) {
            this.atomic.failWrite(fileOutputStreamStartWrite);
            throw e;
        }
    }
}
