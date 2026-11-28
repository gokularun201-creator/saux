package com.wangzan101.mika.teach;

import com.wangzan101.mika.core.learn.teach.TeachCodec;
import com.wangzan101.mika.core.learn.teach.TeachSession;
import com.wangzan101.mika.core.learn.teach.TeachSkill;
import com.wangzan101.mika.core.learn.teach.TeachTrace;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TeachFiles.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\u000bR\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/teach/TeachFiles;", "", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "root", "file", "load", "Lcom/wangzan101/mika/core/learn/teach/TeachSession;", "save", "", "session", "delete", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachFiles {
    public static final int $stable = 8;
    private final File file;
    private final File root;

    public TeachFiles(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        File file = new File(dir, "teach");
        this.root = file;
        this.file = new File(file, "session.json");
    }

    public final synchronized TeachSession load() {
        try {
            if (!this.file.isFile()) {
                return null;
            }
            try {
                try {
                    TeachSession teachSessionDecode = TeachCodec.INSTANCE.decode(FilesKt.readText$default(this.file, null, 1, null));
                    if (!TeachSkill.INSTANCE.getID().matches(teachSessionDecode.getId())) {
                        delete();
                        return null;
                    }
                    TeachSession teachSessionRedactStored = TeachTrace.INSTANCE.redactStored(teachSessionDecode);
                    if (!Intrinsics.areEqual(teachSessionRedactStored, teachSessionDecode)) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            TeachFiles teachFiles = this;
                            save(teachSessionRedactStored);
                            Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    return teachSessionRedactStored;
                } catch (Exception unused) {
                    delete();
                    return null;
                }
            } catch (Exception unused2) {
                delete();
                return null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void save(TeachSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (TeachSkill.INSTANCE.getID().matches(session.getId())) {
            this.root.mkdirs();
            File file = new File(this.root, "session.json.tmp");
            FilesKt.writeText$default(file, TeachCodec.INSTANCE.encode(session), null, 2, null);
            Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    public final synchronized void delete() {
        FilesKt.deleteRecursively(this.root);
    }
}
