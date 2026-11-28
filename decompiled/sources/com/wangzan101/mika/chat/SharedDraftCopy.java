package com.wangzan101.mika.chat;

import com.wangzan101.mika.cap.sandbox.AttachmentFailureReason;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: SharedDraftImporter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH\u0086@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/chat/SharedDraftCopy;", "", "<init>", "()V", "copy", "", "input", "Ljava/io/InputStream;", "tmp", "Ljava/io/File;", "final", "maxBytes", "minFree", "freeBytes", "Lkotlin/Function0;", "(Ljava/io/InputStream;Ljava/io/File;Ljava/io/File;JJLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharedDraftCopy {
    public static final int $stable = 0;
    public static final SharedDraftCopy INSTANCE = new SharedDraftCopy();

    private SharedDraftCopy() {
    }

    public final Object copy(InputStream inputStream, File file, File file2, long j, long j2, Function0<Long> function0, Continuation<? super Long> continuation) throws Throwable {
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                Boxing.boxBoolean(parentFile.mkdirs());
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    FileOutputStream fileOutputStream2 = fileOutputStream;
                    byte[] bArr = new byte[65536];
                    long j3 = 0;
                    while (true) {
                        JobKt.ensureActive(continuation.get$context());
                        if (function0.invoke().longValue() < j2) {
                            throw new SharedDraftCopyException(AttachmentFailureReason.LOW_DEVICE_SPACE, "storage low");
                        }
                        int i = inputStream.read(bArr);
                        if (i < 0) {
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileOutputStream, null);
                            if (!file.renameTo(file2)) {
                                throw new SharedDraftCopyException(AttachmentFailureReason.IO_ERROR, "cannot finish");
                            }
                            return Boxing.boxLong(j3);
                        }
                        j3 += (long) i;
                        if (j3 > j) {
                            throw new SharedDraftCopyException(AttachmentFailureReason.TOO_LARGE, "too large");
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                file.delete();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
