package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.proactive.NoticeJournal;
import com.wangzan101.mika.core.proactive.NoticeJournalData;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.KeyCipher;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeJournalFile.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/proactive/NoticeJournalFile;", "Lcom/wangzan101/mika/proactive/NoticeJournalStore;", "dir", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "clock", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;Lkotlin/jvm/functions/Function0;)V", "poolDir", "file", "tmp", "load", "Lcom/wangzan101/mika/core/proactive/NoticeJournalData;", "save", "", McpCategory.DATA, "wipe", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeJournalFile implements NoticeJournalStore {
    public static final String FILE = "journal.bin";
    public static final String KEY_ALIAS = "mika-proactive-journal";
    public static final int VERSION = 1;
    private final KeyCipher cipher;
    private final Function0<Long> clock;
    private final File file;
    private final File poolDir;
    private final File tmp;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.NoticeJournalFile$1, reason: invalid class name */
    /* JADX INFO: compiled from: NoticeJournalFile.kt */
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

    public NoticeJournalFile(File dir, KeyCipher cipher, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.cipher = cipher;
        this.clock = clock;
        File file = new File(dir, ProactivePrefs.FILE);
        this.poolDir = file;
        this.file = new File(file, FILE);
        this.tmp = new File(file, "journal.bin.tmp");
    }

    public /* synthetic */ NoticeJournalFile(File file, KeyCipher keyCipher, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, keyCipher, (i & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    @Override // com.wangzan101.mika.proactive.NoticeJournalStore
    public synchronized NoticeJournalData load() {
        if (!this.file.exists()) {
            return null;
        }
        try {
            NoticeJournalData noticeJournalData = (NoticeJournalData) StoreCodec.INSTANCE.read(FilesKt.readBytes(this.file), this.cipher, NoticeJournalData.INSTANCE.serializer(), 1);
            if (noticeJournalData == null) {
                wipe();
            }
            return noticeJournalData;
        } catch (Exception e) {
            if (this.clock.invoke().longValue() - this.file.lastModified() > NoticeJournal.KEEP_MS) {
                wipe();
            }
            throw e;
        }
    }

    @Override // com.wangzan101.mika.proactive.NoticeJournalStore
    public synchronized void save(NoticeJournalData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.poolDir.mkdirs();
        byte[] bArrEncrypt = this.cipher.encrypt(StoreCodec.INSTANCE.write(NoticeJournalData.INSTANCE.serializer(), data, 1));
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

    @Override // com.wangzan101.mika.proactive.NoticeJournalStore
    public synchronized void wipe() {
        for (File file : CollectionsKt.listOf((Object[]) new File[]{this.file, this.tmp})) {
            if (file.exists() && !file.delete()) {
                throw new IOException("could not delete " + file.getName());
            }
        }
    }
}
