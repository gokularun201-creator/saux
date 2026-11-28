package com.wangzan101.mika.memory;

import com.wangzan101.mika.core.learn.memory.ProfileBackend;
import com.wangzan101.mika.core.learn.memory.ProfileEntry;
import com.wangzan101.mika.settings.KeyCipher;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: FileProfileBackend.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0016\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/memory/FileProfileBackend;", "Lcom/wangzan101/mika/core/learn/memory/ProfileBackend;", "file", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;)V", "codec", "Lkotlinx/serialization/KSerializer;", "", "Lcom/wangzan101/mika/core/learn/memory/ProfileEntry;", "read", "write", "", "entries", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileProfileBackend implements ProfileBackend {
    public static final int $stable = 8;
    private final KeyCipher cipher;
    private final KSerializer<List<ProfileEntry>> codec;
    private final File file;

    public FileProfileBackend(File file, KeyCipher cipher) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.file = file;
        this.cipher = cipher;
        this.codec = BuiltinSerializersKt.ListSerializer(ProfileEntry.INSTANCE.serializer());
    }

    @Override // com.wangzan101.mika.core.learn.memory.ProfileBackend
    public synchronized List<ProfileEntry> read() {
        return !this.file.exists() ? CollectionsKt.emptyList() : (List) Json.INSTANCE.decodeFromString(this.codec, new String(this.cipher.decrypt(FilesKt.readBytes(this.file)), Charsets.UTF_8));
    }

    @Override // com.wangzan101.mika.core.learn.memory.ProfileBackend
    public synchronized void write(List<ProfileEntry> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.file.getParentFile().mkdirs();
        File file = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
        KeyCipher keyCipher = this.cipher;
        byte[] bytes = Json.INSTANCE.encodeToString(this.codec, entries).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        FilesKt.writeBytes(file, keyCipher.encrypt(bytes));
        Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
    }
}
