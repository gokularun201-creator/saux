package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.proactive.TopicPoolData;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.KeyCipher;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TopicPoolFile.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/proactive/TopicPoolFile;", "Lcom/wangzan101/mika/proactive/TopicPoolStore;", "dir", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "clock", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;Lkotlin/jvm/functions/Function0;)V", "poolDir", "file", "tmp", "load", "Lcom/wangzan101/mika/core/proactive/TopicPoolData;", "save", "", McpCategory.DATA, "dropBroken", "wipe", "delete", "f", "moveAside", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TopicPoolFile implements TopicPoolStore {
    public static final String FILE = "topics.bin";
    public static final String KEY_ALIAS = "mika-proactive-topics";
    public static final int VERSION = 2;
    private final KeyCipher cipher;
    private final Function0<Long> clock;
    private final File file;
    private final File poolDir;
    private final File tmp;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.TopicPoolFile$1, reason: invalid class name */
    /* JADX INFO: compiled from: TopicPoolFile.kt */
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

    public TopicPoolFile(File dir, KeyCipher cipher, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.cipher = cipher;
        this.clock = clock;
        File file = new File(dir, ProactivePrefs.FILE);
        this.poolDir = file;
        this.file = new File(file, FILE);
        this.tmp = new File(file, "topics.bin.tmp");
    }

    public /* synthetic */ TopicPoolFile(File file, KeyCipher keyCipher, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, keyCipher, (i & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    @Override // com.wangzan101.mika.proactive.TopicPoolStore
    public synchronized TopicPoolData load() {
        if (!this.file.exists()) {
            return new TopicPoolData(0, (List) null, (List) null, (Map) null, 15, (DefaultConstructorMarker) null);
        }
        TopicPoolData topicPoolData = (TopicPoolData) StoreCodec.INSTANCE.read(FilesKt.readBytes(this.file), this.cipher, TopicPoolData.INSTANCE.serializer(), 2);
        if (topicPoolData == null) {
            TopicPoolFile topicPoolFile = this;
            moveAside();
            topicPoolData = new TopicPoolData(0, (List) null, (List) null, (Map) null, 15, (DefaultConstructorMarker) null);
        }
        return topicPoolData;
    }

    @Override // com.wangzan101.mika.proactive.TopicPoolStore
    public synchronized void save(TopicPoolData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.poolDir.mkdirs();
        byte[] bArrEncrypt = this.cipher.encrypt(StoreCodec.INSTANCE.write(TopicPoolData.INSTANCE.serializer(), data, INSTANCE.versionOf(data)));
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dropBroken$lambda$2(File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.startsWith$default(name, "topics.bin.broken-", false, 2, (Object) null);
    }

    @Override // com.wangzan101.mika.proactive.TopicPoolStore
    public synchronized void dropBroken() {
        File[] fileArrListFiles = this.poolDir.listFiles(new FileFilter() { // from class: com.wangzan101.mika.proactive.TopicPoolFile$$ExternalSyntheticLambda0
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return TopicPoolFile.dropBroken$lambda$2(file);
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file : fileArrListFiles) {
            delete(file);
        }
    }

    @Override // com.wangzan101.mika.proactive.TopicPoolStore
    public synchronized void wipe() {
        delete(this.file);
        delete(this.tmp);
        dropBroken();
    }

    private final void delete(File f) throws IOException {
        if (!f.exists() || f.delete()) {
            return;
        }
        throw new IOException("could not delete " + f.getName());
    }

    private final void moveAside() throws IOException {
        String str = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US).format(this.clock.invoke());
        File file = new File(this.poolDir, "topics.bin.broken-" + str);
        int i = 1;
        while (file.exists()) {
            file = new File(this.poolDir, "topics.bin.broken-" + str + "-" + i);
            i++;
        }
        Files.move(this.file.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE);
    }

    /* JADX INFO: compiled from: TopicPoolFile.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/proactive/TopicPoolFile$Companion;", "", "<init>", "()V", "VERSION", "", "versionOf", McpCategory.DATA, "Lcom/wangzan101/mika/core/proactive/TopicPoolData;", "FILE", "", "KEY_ALIAS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int versionOf(TopicPoolData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return data.getMerged().isEmpty() ? 1 : 2;
        }
    }
}
