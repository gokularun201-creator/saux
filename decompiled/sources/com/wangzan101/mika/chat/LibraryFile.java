package com.wangzan101.mika.chat;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: FileLibrary.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/chat/LibraryFile;", "", "Input", "Output", "Lcom/wangzan101/mika/chat/LibraryFile$Input;", "Lcom/wangzan101/mika/chat/LibraryFile$Output;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LibraryFile {

    /* JADX INFO: compiled from: FileLibrary.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/chat/LibraryFile$Input;", "Lcom/wangzan101/mika/chat/LibraryFile;", "path", "", "sources", "", "Lcom/wangzan101/mika/chat/InputFileSource;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPath", "()Ljava/lang/String;", "getSources", "()Ljava/util/List;", "name", "getName", "latestAtMs", "", "getLatestAtMs", "()Ljava/lang/Long;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Input implements LibraryFile {
        public static final int $stable = 8;
        private final String path;
        private final List<InputFileSource> sources;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Input copy$default(Input input, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = input.path;
            }
            if ((i & 2) != 0) {
                list = input.sources;
            }
            return input.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public final List<InputFileSource> component2() {
            return this.sources;
        }

        public final Input copy(String path, List<InputFileSource> sources) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(sources, "sources");
            return new Input(path, sources);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.areEqual(this.path, input.path) && Intrinsics.areEqual(this.sources, input.sources);
        }

        public int hashCode() {
            return (this.path.hashCode() * 31) + this.sources.hashCode();
        }

        public String toString() {
            return "Input(path=" + this.path + ", sources=" + this.sources + ")";
        }

        public Input(String path, List<InputFileSource> sources) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(sources, "sources");
            this.path = path;
            this.sources = sources;
        }

        public final String getPath() {
            return this.path;
        }

        public final List<InputFileSource> getSources() {
            return this.sources;
        }

        public final String getName() {
            return StringsKt.substringAfterLast$default(this.path, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        }

        public final Long getLatestAtMs() {
            List<InputFileSource> list = this.sources;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Long atMs = ((InputFileSource) it.next()).getSource().getAtMs();
                if (atMs != null) {
                    arrayList.add(atMs);
                }
            }
            return (Long) CollectionsKt.maxOrNull((Iterable) arrayList);
        }
    }

    /* JADX INFO: compiled from: FileLibrary.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/chat/LibraryFile$Output;", "Lcom/wangzan101/mika/chat/LibraryFile;", "sources", "", "Lcom/wangzan101/mika/chat/SharedFileSource;", "<init>", "(Ljava/util/List;)V", "getSources", "()Ljava/util/List;", "latestAtMs", "", "getLatestAtMs", "()Ljava/lang/Long;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Output implements LibraryFile {
        public static final int $stable = 8;
        private final List<SharedFileSource> sources;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Output copy$default(Output output, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = output.sources;
            }
            return output.copy(list);
        }

        public final List<SharedFileSource> component1() {
            return this.sources;
        }

        public final Output copy(List<SharedFileSource> sources) {
            Intrinsics.checkNotNullParameter(sources, "sources");
            return new Output(sources);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Output) && Intrinsics.areEqual(this.sources, ((Output) other).sources);
        }

        public int hashCode() {
            return this.sources.hashCode();
        }

        public String toString() {
            return "Output(sources=" + this.sources + ")";
        }

        public Output(List<SharedFileSource> sources) {
            Intrinsics.checkNotNullParameter(sources, "sources");
            this.sources = sources;
        }

        public final List<SharedFileSource> getSources() {
            return this.sources;
        }

        public final Long getLatestAtMs() {
            List<SharedFileSource> list = this.sources;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Long atMs = ((SharedFileSource) it.next()).getSource().getAtMs();
                if (atMs != null) {
                    arrayList.add(atMs);
                }
            }
            return (Long) CollectionsKt.maxOrNull((Iterable) arrayList);
        }
    }
}
