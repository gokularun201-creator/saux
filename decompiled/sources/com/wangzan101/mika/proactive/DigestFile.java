package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.proactive.DigestData;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.KeyCipher;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigestFile.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/proactive/DigestFile;", "Lcom/wangzan101/mika/proactive/DigestStore;", "dir", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;)V", "poolDir", "file", "tmp", "load", "Lcom/wangzan101/mika/core/proactive/DigestData;", "save", "", McpCategory.DATA, "wipe", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DigestFile implements DigestStore {
    public static final String FILE = "digest.bin";
    public static final String KEY_ALIAS = "mika-proactive-digest";
    public static final int VERSION = 1;
    private final KeyCipher cipher;
    private final File file;
    private final File poolDir;
    private final File tmp;
    public static final int $stable = 8;

    public DigestFile(File dir, KeyCipher cipher) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.cipher = cipher;
        File file = new File(dir, ProactivePrefs.FILE);
        this.poolDir = file;
        this.file = new File(file, FILE);
        this.tmp = new File(file, "digest.bin.tmp");
    }

    @Override // com.wangzan101.mika.proactive.DigestStore
    public synchronized DigestData load() {
        if (!this.file.exists()) {
            return new DigestData(0, (List) null, (List) null, (List) null, (List) null, 31, (DefaultConstructorMarker) null);
        }
        DigestData digestData = (DigestData) StoreCodec.INSTANCE.read(FilesKt.readBytes(this.file), this.cipher, DigestData.INSTANCE.serializer(), 1);
        if (digestData == null) {
            DigestFile digestFile = this;
            wipe();
            digestData = new DigestData(0, (List) null, (List) null, (List) null, (List) null, 31, (DefaultConstructorMarker) null);
        }
        return digestData;
    }

    @Override // com.wangzan101.mika.proactive.DigestStore
    public synchronized void save(DigestData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.poolDir.mkdirs();
        byte[] bArrEncrypt = this.cipher.encrypt(StoreCodec.INSTANCE.write(DigestData.INSTANCE.serializer(), data, 1));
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

    @Override // com.wangzan101.mika.proactive.DigestStore
    public synchronized void wipe() {
        for (File file : CollectionsKt.listOf((Object[]) new File[]{this.file, this.tmp})) {
            if (file.exists() && !file.delete()) {
                throw new IOException("could not delete " + file.getName());
            }
        }
    }
}
