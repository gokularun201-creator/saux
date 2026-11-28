package com.wangzan101.mika.core.run.trace;

import androidx.core.os.EnvironmentCompat;
import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.task.TaskService;
import io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceRequest;
import io.opentelemetry.proto.common.v1.AnyValue;
import io.opentelemetry.proto.common.v1.ArrayValue;
import io.opentelemetry.proto.common.v1.InstrumentationScope;
import io.opentelemetry.proto.common.v1.KeyValue;
import io.opentelemetry.proto.resource.v1.Resource;
import io.opentelemetry.proto.trace.v1.ResourceSpans;
import io.opentelemetry.proto.trace.v1.ScopeSpans;
import io.opentelemetry.proto.trace.v1.Span;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import okio.ByteString;

/* JADX INFO: compiled from: TraceFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 >2\u00020\u0001:\u0002=>B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J\u0015\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019J\u0015\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u001dJ%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000bH\u0000¢\u0006\u0002\b#J#\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u000b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0000¢\u0006\u0002\b)J\u0018\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010+2\u0006\u0010%\u001a\u00020\u000bH\u0002J\u001d\u0010,\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020!H\u0000¢\u0006\u0002\b.J$\u0010/\u001a\u0004\u0018\u0001002\u0006\u0010%\u001a\u00020\u000b2\b\b\u0002\u00101\u001a\u00020\u001f2\b\b\u0002\u00102\u001a\u00020\u001fJ\u000e\u00103\u001a\b\u0012\u0004\u0012\u00020\u00180'H\u0002J\f\u00104\u001a\b\u0012\u0004\u0012\u0002050'J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00020\u00180'H\u0002J\u0012\u00107\u001a\u0004\u0018\u00010\u000b2\u0006\u0010%\u001a\u00020\u000bH\u0002J\u0016\u00108\u001a\u00020!2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00180'H\u0002J\u0016\u00109\u001a\u00020\u00142\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u001bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/wangzan101/mika/core/run/trace/TraceArchive;", "", "dir", "Ljava/io/File;", "disk", "Lcom/wangzan101/mika/core/run/trace/TraceDisk;", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/core/run/trace/TraceDisk;)V", "getDir$core", "()Ljava/io/File;", "runId", "", "getRunId", "()Ljava/lang/String;", "root", "getRoot$core", "spanDir", "bodyDir", "blobs", "initialize", "", "initialize$core", "store", "message", "Lio/opentelemetry/proto/trace/v1/Span;", "store$core", "hasBlock", "", "key", "hasBlock$core", "putBlock", "", "bytes", "", "path", "putBlock$core", "writeBody", "id", "parts", "", "Lcom/wangzan101/mika/core/run/trace/BodyPart;", "writeBody$core", "content", "Lkotlin/sequences/Sequence;", "writeReply", McpCategory.DATA, "writeReply$core", "bodyPage", "Lcom/wangzan101/mika/core/run/trace/TraceArchive$Page;", "offset", "limit", "spans", "rows", "Lcom/wangzan101/mika/core/run/trace/TraceRow;", "exportSpans", "legacyReplyTruncation", "payload", "save", "output", "Ljava/io/OutputStream;", "includeBody", "Page", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TraceArchive {
    private final File blobs;
    private final File bodyDir;
    private final File dir;
    private final TraceDisk disk;
    private final File root;
    private final File spanDir;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex SPAN_ID = new Regex("[a-f0-9]{16}");
    private static final Regex BLOCK_ID = new Regex("[a-f0-9]{64}");

    public TraceArchive(File dir, TraceDisk disk) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(disk, "disk");
        this.dir = dir;
        this.disk = disk;
        this.root = new File(dir, "root.pb");
        this.spanDir = new File(dir, "spans");
        this.bodyDir = new File(dir, "requests");
        this.blobs = new File(dir, "blocks");
    }

    /* JADX INFO: renamed from: getDir$core, reason: from getter */
    public final File getDir() {
        return this.dir;
    }

    public final String getRunId() {
        String name = this.dir.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    /* JADX INFO: renamed from: getRoot$core, reason: from getter */
    public final File getRoot() {
        return this.root;
    }

    public final void initialize$core() throws IOException {
        if (!this.spanDir.mkdir() || !this.bodyDir.mkdir() || !this.blobs.mkdir()) {
            throw new IOException("trace directory");
        }
    }

    public final void store$core(Span message) {
        File file;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getParentSpanId().isEmpty()) {
            file = this.root;
        } else {
            file = new File(this.spanDir, INSTANCE.id(message) + ".pb");
        }
        TraceDisk traceDisk = this.disk;
        File file2 = this.dir;
        byte[] byteArray = message.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        traceDisk.write(file2, file, byteArray, "span");
    }

    public final boolean hasBlock$core(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new File(this.blobs, key).isFile();
    }

    public final int putBlock$core(String key, byte[] bytes, String path) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(this.blobs, key);
        if (file.exists()) {
            return 0;
        }
        this.disk.write(this.dir, file, bytes, path);
        return bytes.length;
    }

    public final int writeBody$core(String id, List<BodyPart> parts) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(parts, "parts");
        Json.Companion companion = Json.INSTANCE;
        companion.getSerializersModule();
        byte[] bytes = companion.encodeToString(new ArrayListSerializer(BodyPart.INSTANCE.serializer()), parts).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        this.disk.write(this.dir, new File(this.bodyDir, id + ".json"), bytes, "request_manifest");
        return bytes.length;
    }

    private final Sequence<String> content(String id) {
        if (!SPAN_ID.matches(id)) {
            return null;
        }
        File file = new File(this.bodyDir, id + ".json");
        if (file.isFile()) {
            return SequencesKt.sequence(new AnonymousClass1(file, this, id, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.trace.TraceArchive$content$1, reason: invalid class name */
    /* JADX INFO: compiled from: TraceFiles.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.trace.TraceArchive$content$1", f = "TraceFiles.kt", i = {0, 0, 1, 1, 2, 3, 4, 4}, l = {74, 77, 79, 80, 84, DesktopProfile.WINDOW_CHROME_PX}, m = "invokeSuspend", n = {"$this$sequence", "part", "$this$sequence", "part", "$this$sequence", "$this$sequence", "$this$sequence", TaskService.KEY_REPLY}, s = {"L$0", "L$2", "L$0", "L$2", "L$0", "L$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super String>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ File $manifest;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ TraceArchive this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(File file, TraceArchive traceArchive, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$manifest = file;
            this.this$0 = traceArchive;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$manifest, this.this$0, this.$id, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super String> sequenceScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0091  */
        /* JADX WARN: Code duplicated, block: B:17:0x00bf A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:21:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:23:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:25:0x00f4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:30:0x0107  */
        /* JADX WARN: Code duplicated, block: B:32:0x011b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:36:0x0132 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0130 -> B:13:0x008b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 406
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.run.trace.TraceArchive.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void writeReply$core(String id, byte[] data) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        this.disk.write(this.dir, new File(this.bodyDir, id + ".reply"), data, "response");
    }

    /* JADX INFO: compiled from: TraceFiles.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/run/trace/TraceArchive$Page;", "", "text", "", "hasMore", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getHasMore", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Page {
        private final boolean hasMore;
        private final String text;

        public static /* synthetic */ Page copy$default(Page page, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = page.text;
            }
            if ((i & 2) != 0) {
                z = page.hasMore;
            }
            return page.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getHasMore() {
            return this.hasMore;
        }

        public final Page copy(String text, boolean hasMore) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Page(text, hasMore);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Page)) {
                return false;
            }
            Page page = (Page) other;
            return Intrinsics.areEqual(this.text, page.text) && this.hasMore == page.hasMore;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + Boolean.hashCode(this.hasMore);
        }

        public String toString() {
            return "Page(text=" + this.text + ", hasMore=" + this.hasMore + ")";
        }

        public Page(String text, boolean z) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.hasMore = z;
        }

        public final boolean getHasMore() {
            return this.hasMore;
        }

        public final String getText() {
            return this.text;
        }
    }

    public static /* synthetic */ Page bodyPage$default(TraceArchive traceArchive, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 3000;
        }
        return traceArchive.bodyPage(str, i, i2);
    }

    public final Page bodyPage(String id, int offset, int limit) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (offset < 0 || 1 > limit || limit >= 65537) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Sequence<String> sequenceContent = content(id);
        if (sequenceContent == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : sequenceContent) {
            if (offset >= str.length()) {
                offset -= str.length();
            } else {
                int iMin = Math.min(str.length(), (offset + limit) - sb.length());
                sb.append((CharSequence) str, offset, iMin);
                if (iMin < str.length()) {
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return new Page(string, true);
                }
                offset = 0;
            }
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return new Page(string2, false);
    }

    private final List<Span> spans() {
        File[] fileArrListFiles = this.spanDir.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            Intrinsics.checkNotNull(file);
            if (Intrinsics.areEqual(FilesKt.getExtension(file), "pb")) {
                arrayList.add(file);
            }
        }
        ArrayList<File> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (File file2 : arrayList2) {
            Intrinsics.checkNotNull(file2);
            arrayList3.add(Span.parseFrom(FilesKt.readBytes(file2)));
        }
        return CollectionsKt.plus((Collection) CollectionsKt.listOf(Span.parseFrom(FilesKt.readBytes(this.root))), (Iterable) CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.wangzan101.mika.core.run.trace.TraceArchive$spans$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Long lValueOf;
                T next;
                T next2;
                AnyValue value;
                AnyValue value2;
                List<KeyValue> attributesList = ((Span) t).getAttributesList();
                Intrinsics.checkNotNullExpressionValue(attributesList, "getAttributesList(...)");
                Iterator<T> it = attributesList.iterator();
                do {
                    lValueOf = null;
                    if (!it.hasNext()) {
                        next = (T) null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((KeyValue) next).getKey(), "mika.sequence"));
                KeyValue keyValue = next;
                Long lValueOf2 = (keyValue == null || (value2 = keyValue.getValue()) == null) ? null : Long.valueOf(value2.getIntValue());
                List<KeyValue> attributesList2 = ((Span) t2).getAttributesList();
                Intrinsics.checkNotNullExpressionValue(attributesList2, "getAttributesList(...)");
                Iterator<T> it2 = attributesList2.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = (T) null;
                        break;
                    }
                    next2 = it2.next();
                } while (!Intrinsics.areEqual(((KeyValue) next2).getKey(), "mika.sequence"));
                KeyValue keyValue2 = next2;
                if (keyValue2 != null && (value = keyValue2.getValue()) != null) {
                    lValueOf = Long.valueOf(value.getIntValue());
                }
                return ComparisonsKt.compareValues(lValueOf2, lValueOf);
            }
        }));
    }

    public final List<TraceRow> rows() {
        String stringValue;
        List<Span> listSpans = spans();
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSpans, 10));
        for (Span span : listSpans) {
            List<KeyValue> attributesList = span.getAttributesList();
            Intrinsics.checkNotNullExpressionValue(attributesList, "getAttributesList(...)");
            List<KeyValue> list = attributesList;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, i)), 16));
            for (KeyValue keyValue : list) {
                Pair pair = TuplesKt.to(keyValue.getKey(), keyValue.getValue());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            String strId = INSTANCE.id(span);
            String name = span.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            AnyValue anyValue = (AnyValue) linkedHashMap.get("mika.step.index");
            Long lValueOf = anyValue != null ? Long.valueOf(anyValue.getIntValue()) : null;
            AnyValue anyValue2 = (AnyValue) linkedHashMap.get("mika.attempt");
            Long lValueOf2 = anyValue2 != null ? Long.valueOf(anyValue2.getIntValue()) : null;
            AnyValue anyValue3 = (AnyValue) linkedHashMap.get("mika.status");
            if (anyValue3 == null || (stringValue = anyValue3.getStringValue()) == null) {
                stringValue = "partial";
            }
            String str = stringValue;
            AnyValue anyValue4 = (AnyValue) linkedHashMap.get("gen_ai.usage.input_tokens");
            Long lValueOf3 = anyValue4 != null ? Long.valueOf(anyValue4.getIntValue()) : null;
            AnyValue anyValue5 = (AnyValue) linkedHashMap.get("gen_ai.usage.cache_read.input_tokens");
            Long lValueOf4 = anyValue5 != null ? Long.valueOf(anyValue5.getIntValue()) : null;
            AnyValue anyValue6 = (AnyValue) linkedHashMap.get("gen_ai.usage.output_tokens");
            Long lValueOf5 = anyValue6 != null ? Long.valueOf(anyValue6.getIntValue()) : null;
            long millis = TimeUnit.NANOSECONDS.toMillis(span.getEndTimeUnixNano() - span.getStartTimeUnixNano());
            AnyValue anyValue7 = (AnyValue) linkedHashMap.get("mika.context.first_changed_block");
            String stringValue2 = anyValue7 != null ? anyValue7.getStringValue() : null;
            AnyValue anyValue8 = (AnyValue) linkedHashMap.get("mika.context.change");
            String stringValue3 = anyValue8 != null ? anyValue8.getStringValue() : null;
            AnyValue anyValue9 = (AnyValue) linkedHashMap.get("mika.request.captured");
            boolean z = anyValue9 != null && anyValue9.getBoolValue();
            AnyValue anyValue10 = (AnyValue) linkedHashMap.get("gen_ai.tool.call.id");
            arrayList.add(new TraceRow(strId, name, lValueOf, lValueOf2, str, lValueOf3, lValueOf4, lValueOf5, millis, stringValue2, stringValue3, z, anyValue10 != null ? anyValue10.getStringValue() : null));
            i = 10;
        }
        return arrayList;
    }

    private final List<Span> exportSpans() {
        boolean z;
        Span span;
        List<BodyPart> listEmptyList;
        String strLegacyReplyTruncation;
        Span spanBuild;
        List<Span> listSpans = spans();
        Span span2 = (Span) CollectionsKt.first((List) listSpans);
        List<KeyValue> attributesList = span2.getAttributesList();
        String str = "getAttributesList(...)";
        Intrinsics.checkNotNullExpressionValue(attributesList, "getAttributesList(...)");
        List<KeyValue> list = attributesList;
        int i = 1;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                if (Intrinsics.areEqual(((KeyValue) it.next()).getKey(), "mika.trace.format_version")) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        if (!z && !Intrinsics.areEqual(INSTANCE.attribute(span2, "mika.status"), "partial")) {
            return listSpans;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String strAttribute = INSTANCE.attribute(span2, "mika.trace.stop_reason");
        if (strAttribute != null) {
            linkedHashSet.add(strAttribute);
        }
        List<Span> listDrop = CollectionsKt.drop(listSpans, 1);
        int i2 = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDrop, 10));
        for (Span span3 : listDrop) {
            List<KeyValue> attributesList2 = span3.getAttributesList();
            Intrinsics.checkNotNullExpressionValue(attributesList2, str);
            List<KeyValue> list2 = attributesList2;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                str = str;
                i2 = i2;
                arrayList = arrayList;
                spanBuild = span3;
            } else {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        str = str;
                        i2 = i2;
                        arrayList = arrayList;
                        spanBuild = span3;
                    } else if (Intrinsics.areEqual(((KeyValue) it2.next()).getKey(), "mika.attempt")) {
                        Span.Builder builder = span3.toBuilder();
                        File file = new File(this.bodyDir, INSTANCE.id(span3) + ".json");
                        String str2 = null;
                        if (file.isFile()) {
                            try {
                                Json.Companion companion = Json.INSTANCE;
                                String text$default = FilesKt.readText$default(file, null, i, null);
                                companion.getSerializersModule();
                                listEmptyList = (List) companion.decodeFromString(new ArrayListSerializer(BodyPart.INSTANCE.serializer()), text$default);
                                span = span3;
                            } catch (IOException unused) {
                                span = span3;
                                exportSpans$lambda$9$truncated(linkedHashSet, builder, "request_manifest", "manifest_unreadable", span3.getStartTimeUnixNano());
                                listEmptyList = CollectionsKt.emptyList();
                            } catch (SerializationException unused2) {
                                span = span3;
                                exportSpans$lambda$9$truncated(linkedHashSet, builder, "request_manifest", "manifest_unreadable", span.getStartTimeUnixNano());
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            for (BodyPart bodyPart : listEmptyList) {
                                if (bodyPart.getTruncated()) {
                                    String reason = bodyPart.getReason();
                                    if (reason == null) {
                                        reason = bodyPart.getBlob() == null ? "run_body_limit" : "block_limit";
                                    }
                                    exportSpans$lambda$9$truncated(linkedHashSet, builder, bodyPart.getPath(), reason, span.getStartTimeUnixNano());
                                }
                            }
                        } else {
                            str = str;
                            str2 = null;
                            span = span3;
                            i2 = i2;
                            arrayList = arrayList;
                        }
                        Companion companion2 = INSTANCE;
                        String strAttribute2 = companion2.attribute(span, "mika.trace.reply_truncation");
                        if (strAttribute2 == null) {
                            strLegacyReplyTruncation = z ? legacyReplyTruncation(companion2.id(span)) : str2;
                        } else {
                            strLegacyReplyTruncation = strAttribute2;
                        }
                        if (strLegacyReplyTruncation != null) {
                            exportSpans$lambda$9$truncated(linkedHashSet, builder, "response", strLegacyReplyTruncation, span.getEndTimeUnixNano());
                        }
                        spanBuild = builder.build();
                    } else {
                        i = 1;
                    }
                }
            }
            arrayList.add(spanBuild);
            i2 = i2;
            arrayList = arrayList;
            str = str;
            i = 1;
        }
        String str3 = str;
        int i3 = i2;
        ArrayList arrayList2 = arrayList;
        Companion companion3 = INSTANCE;
        if (Intrinsics.areEqual(companion3.attribute(span2, "mika.status"), "partial")) {
            if (span2.getStartTimeUnixNano() == span2.getEndTimeUnixNano()) {
                linkedHashSet.add("not_finalized");
            }
            if (z && Intrinsics.areEqual(companion3.attribute(span2, "mika.run.outcome"), RemoteStatus.CANCELLED)) {
                linkedHashSet.add("run_cancelled");
            }
            if (linkedHashSet.isEmpty()) {
                linkedHashSet.add(EnvironmentCompat.MEDIA_UNKNOWN);
            }
        }
        if (linkedHashSet.isEmpty()) {
            return listSpans;
        }
        ArrayValue.Builder builderNewBuilder = ArrayValue.newBuilder();
        LinkedHashSet linkedHashSet2 = linkedHashSet;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkedHashSet2, i3));
        Iterator it3 = linkedHashSet2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(AnyValue.newBuilder().setStringValue((String) it3.next()).build());
        }
        Span.Builder builderAddAttributes = span2.toBuilder().addAttributes(KeyValue.newBuilder().setKey("mika.trace.partial_reasons").setValue(AnyValue.newBuilder().setArrayValue(builderNewBuilder.addAllValues(arrayList3))));
        if (!Intrinsics.areEqual(INSTANCE.attribute(span2, "mika.status"), "partial")) {
            List<KeyValue> attributesList3 = span2.getAttributesList();
            Intrinsics.checkNotNullExpressionValue(attributesList3, str3);
            Iterator<KeyValue> it4 = attributesList3.iterator();
            int i4 = 0;
            while (true) {
                if (!it4.hasNext()) {
                    i4 = -1;
                    break;
                }
                if (Intrinsics.areEqual(it4.next().getKey(), "mika.status")) {
                    break;
                }
                i4++;
            }
            builderAddAttributes.setAttributes(i4, INSTANCE.textAttribute("mika.status", "partial"));
        }
        return CollectionsKt.plus((Collection) CollectionsKt.listOf(builderAddAttributes.build()), (Iterable) arrayList2);
    }

    private static final void exportSpans$lambda$9$truncated(LinkedHashSet<String> linkedHashSet, Span.Builder builder, String str, String str2, long j) {
        linkedHashSet.add(str2);
        Span.Event.Builder timeUnixNano = Span.Event.newBuilder().setName("mika.trace.truncated").setTimeUnixNano(j);
        Companion companion = INSTANCE;
        builder.addEvents(timeUnixNano.addAttributes(companion.textAttribute("mika.block.path", str)).addAttributes(companion.textAttribute("mika.truncation.reason", str2)));
    }

    private final String legacyReplyTruncation(String id) throws IOException {
        String str;
        File file = new File(this.bodyDir, id + ".reply");
        if (!file.isFile()) {
            return null;
        }
        byte[] bytes = "\n[truncated]".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            RandomAccessFile randomAccessFile2 = randomAccessFile;
            int iMin = (int) Math.min(randomAccessFile2.length(), bytes.length);
            long j = iMin;
            randomAccessFile2.seek(randomAccessFile2.length() - j);
            byte[] bArr = new byte[iMin];
            randomAccessFile2.readFully(bArr);
            if (Arrays.equals(bArr, bytes)) {
                str = "block_limit";
            } else {
                str = (randomAccessFile2.length() == j && Intrinsics.areEqual(StringsKt.decodeToString(bArr), "[truncated]")) ? "run_body_limit" : null;
            }
            CloseableKt.closeFinally(randomAccessFile, null);
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(randomAccessFile, th);
                throw th2;
            }
        }
    }

    private final byte[] payload(List<Span> spans) {
        byte[] byteArray = ExportTraceServiceRequest.newBuilder().addResourceSpans(ResourceSpans.newBuilder().setResource(Resource.newBuilder().addAttributes(KeyValue.newBuilder().setKey("service.name").setValue(AnyValue.newBuilder().setStringValue("Mika")))).addScopeSpans(ScopeSpans.newBuilder().setScope(InstrumentationScope.newBuilder().setName("mika.harness")).addAllSpans(spans))).build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public final void save(final OutputStream output, final boolean includeBody) {
        Intrinsics.checkNotNullParameter(output, "output");
        this.disk.read(this.dir, new Function0() { // from class: com.wangzan101.mika.core.run.trace.TraceArchive$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TraceArchive.save$lambda$15(this.f$0, includeBody, output);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit save$lambda$15(TraceArchive traceArchive, boolean z, OutputStream outputStream) throws IOException {
        List<Span> listExportSpans = traceArchive.exportSpans();
        byte[] bArrPayload = traceArchive.payload(listExportSpans);
        if (!z) {
            outputStream.write(bArrPayload);
            return Unit.INSTANCE;
        }
        ZipOutputStream zipOutputStream = new ZipOutputStream(outputStream);
        try {
            ZipOutputStream zipOutputStream2 = zipOutputStream;
            zipOutputStream2.putNextEntry(new ZipEntry("trace.pb"));
            zipOutputStream2.write(bArrPayload);
            zipOutputStream2.closeEntry();
            Iterator<Span> it = listExportSpans.iterator();
            while (it.hasNext()) {
                String strId = INSTANCE.id(it.next());
                Sequence<String> sequenceContent = traceArchive.content(strId);
                if (sequenceContent != null) {
                    zipOutputStream2.putNextEntry(new ZipEntry("requests/" + strId + ".txt"));
                    Iterator<String> it2 = sequenceContent.iterator();
                    while (it2.hasNext()) {
                        byte[] bytes = it2.next().getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        zipOutputStream2.write(bytes);
                    }
                    zipOutputStream2.closeEntry();
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipOutputStream, null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: TraceFiles.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0016\u0010\r\u001a\u0004\u0018\u00010\u000b*\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\f\u0010\u000f\u001a\u00020\u000b*\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/run/trace/TraceArchive$Companion;", "", "<init>", "()V", "SPAN_ID", "Lkotlin/text/Regex;", "BLOCK_ID", "textAttribute", "Lio/opentelemetry/proto/common/v1/KeyValue;", "kotlin.jvm.PlatformType", "key", "", "value", "attribute", "Lio/opentelemetry/proto/trace/v1/Span;", "id", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final KeyValue textAttribute(String key, String value) {
            return KeyValue.newBuilder().setKey(key).setValue(AnyValue.newBuilder().setStringValue(value)).build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String attribute(Span span, String str) {
            Object next;
            AnyValue value;
            List<KeyValue> attributesList = span.getAttributesList();
            Intrinsics.checkNotNullExpressionValue(attributesList, "getAttributesList(...)");
            Iterator<T> it = attributesList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((KeyValue) next).getKey(), str));
            KeyValue keyValue = (KeyValue) next;
            if (keyValue == null || (value = keyValue.getValue()) == null) {
                return null;
            }
            return value.getStringValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String id(Span span) {
            ByteString.Companion companion = ByteString.INSTANCE;
            byte[] byteArray = span.getSpanId().toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return ByteString.Companion.of$default(companion, byteArray, 0, 0, 3, null).hex();
        }
    }
}
