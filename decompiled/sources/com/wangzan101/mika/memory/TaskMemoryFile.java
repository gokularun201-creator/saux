package com.wangzan101.mika.memory;

import android.security.keystore.UserNotAuthenticatedException;
import com.wangzan101.mika.core.learn.memory.TaskMemory;
import com.wangzan101.mika.core.learn.memory.TaskMemoryPersistence;
import com.wangzan101.mika.settings.KeyCipher;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.KeyStoreException;
import java.security.ProviderException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: TaskMemoryFile.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u0016\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u0006\u0010\u0018\u001a\u00020\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/memory/TaskMemoryFile;", "Lcom/wangzan101/mika/core/learn/memory/TaskMemoryPersistence;", "dir", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "clock", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;Lkotlin/jvm/functions/Function0;)V", "memDir", "file", "tmp", "json", "Lkotlinx/serialization/json/Json;", "serializer", "Lkotlinx/serialization/KSerializer;", "", "Lcom/wangzan101/mika/core/learn/memory/TaskMemory;", "load", "save", "", "items", "wipe", "moveAside", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskMemoryFile implements TaskMemoryPersistence {

    @Deprecated
    public static final String FILE = "task_memory.bin";
    private final KeyCipher cipher;
    private final Function0<Long> clock;
    private final File file;
    private final Json json;
    private final File memDir;
    private final KSerializer<List<TaskMemory>> serializer;
    private final File tmp;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public TaskMemoryFile(File dir, KeyCipher cipher, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.cipher = cipher;
        this.clock = clock;
        File file = new File(dir, "task_memory");
        this.memDir = file;
        this.file = new File(file, FILE);
        this.tmp = new File(file, "task_memory.bin.tmp");
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.memory.TaskMemoryFile$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskMemoryFile.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.serializer = BuiltinSerializersKt.ListSerializer(TaskMemory.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.learn.memory.TaskMemoryPersistence
    public synchronized List<TaskMemory> load() {
        List<TaskMemory> listEmptyList;
        if (!this.file.exists()) {
            return CollectionsKt.emptyList();
        }
        try {
            listEmptyList = (List) this.json.decodeFromString(this.serializer, new String(this.cipher.decrypt(FilesKt.readBytes(this.file)), Charsets.UTF_8));
        } catch (Exception e) {
            if ((e instanceof UserNotAuthenticatedException) || (e instanceof KeyStoreException) || (e instanceof ProviderException)) {
                throw e;
            }
            moveAside();
            listEmptyList = CollectionsKt.emptyList();
        }
        return listEmptyList;
    }

    @Override // com.wangzan101.mika.core.learn.memory.TaskMemoryPersistence
    public synchronized void save(List<TaskMemory> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.memDir.mkdirs();
        KeyCipher keyCipher = this.cipher;
        byte[] bytes = this.json.encodeToString(this.serializer, items).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrEncrypt = keyCipher.encrypt(bytes);
        FileOutputStream fileOutputStream = new FileOutputStream(this.tmp);
        try {
            FileOutputStream fileOutputStream2 = fileOutputStream;
            fileOutputStream2.write(bArrEncrypt);
            fileOutputStream2.getFD().sync();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
            Files.move(this.tmp.toPath(), this.file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public final synchronized void wipe() {
        File[] fileArrListFiles = this.memDir.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
    }

    private final void moveAside() throws IOException {
        String str = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US).format(this.clock.invoke());
        File file = new File(this.memDir, "task_memory.bin.broken-" + str);
        int i = 1;
        while (file.exists()) {
            file = new File(this.memDir, "task_memory.bin.broken-" + str + "-" + i);
            i++;
        }
        Files.move(this.file.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE);
    }

    /* JADX INFO: compiled from: TaskMemoryFile.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/memory/TaskMemoryFile$Companion;", "", "<init>", "()V", "FILE", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
