package com.wangzan101.mika.browser;

import com.wangzan101.mika.mcp.ui.McpCategory;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: BrowserDownloads.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\nJ\u001c\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0014J\u0006\u0010\u0015\u001a\u00020\u0012J\b\u0010\u0016\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/browser/DownloadIds;", "", "file", "Ljava/io/File;", "limit", "", "<init>", "(Ljava/io/File;I)V", "ids", "Ljava/util/LinkedHashSet;", "", "Lkotlin/collections/LinkedHashSet;", "add", "", "id", "remove", "pruneMissing", "queried", "", "found", "", McpCategory.ALL, "save", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadIds {
    public static final int $stable = 8;
    private final File file;
    private final LinkedHashSet<Long> ids;
    private final int limit;

    public DownloadIds(File file, int i) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.limit = i;
        this.ids = new LinkedHashSet<>();
        try {
            Result.Companion companion = Result.INSTANCE;
            DownloadIds downloadIds = this;
            if (this.file.isFile()) {
                List lines$default = FilesKt.readLines$default(this.file, null, 1, null);
                ArrayList arrayList = new ArrayList();
                Iterator it = lines$default.iterator();
                while (it.hasNext()) {
                    Long longOrNull = StringsKt.toLongOrNull(StringsKt.trim((CharSequence) it.next()).toString());
                    if (longOrNull != null) {
                        arrayList.add(longOrNull);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    this.ids.add(Long.valueOf(((Number) it2.next()).longValue()));
                }
            }
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public /* synthetic */ DownloadIds(File file, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i2 & 2) != 0 ? 200 : i);
    }

    public final synchronized void add(long id) {
        this.ids.add(Long.valueOf(id));
        while (this.ids.size() > this.limit) {
            LinkedHashSet<Long> linkedHashSet = this.ids;
            linkedHashSet.remove(CollectionsKt.first(linkedHashSet));
        }
        save();
    }

    public final synchronized void remove(long id) {
        if (this.ids.remove(Long.valueOf(id))) {
            save();
        }
    }

    public final synchronized void pruneMissing(long[] queried, Set<Long> found) {
        Intrinsics.checkNotNullParameter(queried, "queried");
        Intrinsics.checkNotNullParameter(found, "found");
        LinkedHashSet<Long> linkedHashSet = this.ids;
        ArrayList arrayList = new ArrayList();
        for (long j : queried) {
            if (!found.contains(Long.valueOf(j))) {
                arrayList.add(Long.valueOf(j));
            }
        }
        if (linkedHashSet.removeAll(CollectionsKt.toSet(arrayList))) {
            save();
        }
    }

    public final synchronized long[] all() {
        return CollectionsKt.toLongArray(this.ids);
    }

    private final void save() {
        try {
            Result.Companion companion = Result.INSTANCE;
            DownloadIds downloadIds = this;
            File parentFile = this.file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File file = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
            FilesKt.writeText$default(file, CollectionsKt.joinToString$default(this.ids, StringUtils.LF, null, null, 0, null, null, 62, null), null, 2, null);
            if (!file.renameTo(this.file)) {
                FilesKt.writeText$default(this.file, FilesKt.readText$default(file, null, 1, null), null, 2, null);
                file.delete();
            }
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }
}
