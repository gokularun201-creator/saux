package com.wangzan101.mika.personal;

import com.wangzan101.mika.core.model.usage.TokenBudgetLimits;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PersonalReplayStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\u0006\u0010\u0014\u001a\u00020\fJ\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001bJ\u001a\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/personal/PersonalReplayStore;", "", "root", "Ljava/io/File;", "limitBytes", "", "clock", "Lkotlin/Function0;", "<init>", "(Ljava/io/File;JLkotlin/jvm/functions/Function0;)V", "active", "", "", "recordings", "", "", "Lcom/wangzan101/mika/personal/PersonalReplayFrame;", "bytesUsed", "begin", "", "id", "end", "frames", "", "append", "", "bytes", "", "readRecordings", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PersonalReplayStore {
    public static final int $stable = 8;
    private final Set<String> active;
    private long bytesUsed;
    private final Function0<Long> clock;
    private final long limitBytes;
    private Map<String, List<PersonalReplayFrame>> recordings;
    private final File root;

    public PersonalReplayStore(File root, long j, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.root = root;
        this.limitBytes = j;
        this.clock = clock;
        this.active = new LinkedHashSet();
        Map<String, List<PersonalReplayFrame>> recordings = readRecordings();
        this.recordings = recordings;
        Iterator it = CollectionsKt.flatten(recordings.values()).iterator();
        long length = 0;
        while (it.hasNext()) {
            length += ((PersonalReplayFrame) it.next()).getFile().length();
        }
        this.bytesUsed = length;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.personal.PersonalReplayStore$1, reason: invalid class name */
    /* JADX INFO: compiled from: PersonalReplayStore.kt */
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

    public /* synthetic */ PersonalReplayStore(File file, long j, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? TokenBudgetLimits.MAX : j, (i & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final synchronized void begin(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!new Regex("[A-Za-z0-9_-]+").matches(id)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.active.add(id);
    }

    public final synchronized void end(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.active.remove(id);
    }

    public final synchronized List<PersonalReplayFrame> frames(String id) {
        List<PersonalReplayFrame> list;
        Intrinsics.checkNotNullParameter(id, "id");
        List<PersonalReplayFrame> list2 = this.recordings.get(id);
        list = list2 != null ? CollectionsKt.toList(list2) : null;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        return list;
    }

    public final synchronized boolean append(String id, byte[] bytes) {
        PersonalReplayFrame personalReplayFrame;
        Object obj;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        boolean z = false;
        if (this.active.contains(id) && bytes.length != 0 && bytes.length <= this.limitBytes) {
            while (true) {
                long atMs = 0;
                if (this.bytesUsed + ((long) bytes.length) <= this.limitBytes) {
                    File file = new File(this.root, id);
                    long jLongValue = this.clock.invoke().longValue();
                    List<PersonalReplayFrame> list = this.recordings.get(id);
                    if (list != null && (personalReplayFrame = (PersonalReplayFrame) CollectionsKt.lastOrNull((List) list)) != null) {
                        atMs = personalReplayFrame.getAtMs();
                    }
                    long jMax = Math.max(jLongValue, atMs + 1);
                    File file2 = new File(file, jMax + ".jpg");
                    File file3 = new File(file, ".pending");
                    try {
                        file.mkdirs();
                        FilesKt.writeBytes(file3, bytes);
                        if (!file3.renameTo(file2)) {
                            file3.delete();
                            return false;
                        }
                        Map<String, List<PersonalReplayFrame>> map = this.recordings;
                        ArrayList arrayList = map.get(id);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            map.put(id, arrayList);
                        }
                        arrayList.add(new PersonalReplayFrame(jMax, file2));
                        this.bytesUsed += (long) bytes.length;
                        file3.delete();
                        z = true;
                    } catch (IOException unused) {
                        file3.delete();
                    } catch (Throwable th) {
                        file3.delete();
                        throw th;
                    }
                    return z;
                }
                Set<Map.Entry<String, List<PersonalReplayFrame>>> setEntrySet = this.recordings.entrySet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : setEntrySet) {
                    if (!this.active.contains(((Map.Entry) obj2).getKey())) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it = arrayList2.iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    if (it.hasNext()) {
                        long atMs2 = ((PersonalReplayFrame) CollectionsKt.first((List) ((Map.Entry) next).getValue())).getAtMs();
                        do {
                            Object next2 = it.next();
                            long atMs3 = ((PersonalReplayFrame) CollectionsKt.first((List) ((Map.Entry) next2).getValue())).getAtMs();
                            if (atMs2 > atMs3) {
                                next = next2;
                                atMs2 = atMs3;
                            }
                        } while (it.hasNext());
                    }
                    obj = next;
                } else {
                    obj = null;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (entry == null) {
                    return false;
                }
                Iterator it2 = ((Iterable) entry.getValue()).iterator();
                long length = 0;
                while (it2.hasNext()) {
                    length += ((PersonalReplayFrame) it2.next()).getFile().length();
                }
                if (!FilesKt.deleteRecursively(new File(this.root, (String) entry.getKey()))) {
                    Map<String, List<PersonalReplayFrame>> recordings = readRecordings();
                    this.recordings = recordings;
                    Iterator it3 = CollectionsKt.flatten(recordings.values()).iterator();
                    while (it3.hasNext()) {
                        atMs += ((PersonalReplayFrame) it3.next()).getFile().length();
                    }
                    this.bytesUsed = atMs;
                    return false;
                }
                this.recordings.remove(entry.getKey());
                this.bytesUsed -= length;
            }
        }
        return false;
    }

    private final Map<String, List<PersonalReplayFrame>> readRecordings() {
        Object personalReplayFrame;
        Long longOrNull;
        File[] fileArrListFiles = this.root.listFiles(new FileFilter() { // from class: com.wangzan101.mika.personal.PersonalReplayStore$$ExternalSyntheticLambda0
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return file.isDirectory();
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            new File(file, ".pending").delete();
            File[] fileArrListFiles2 = file.listFiles();
            if (fileArrListFiles2 == null) {
                fileArrListFiles2 = new File[0];
            }
            ArrayList arrayList2 = new ArrayList();
            int length = fileArrListFiles2.length;
            int i = 0;
            while (true) {
                personalReplayFrame = null;
                if (i >= length) {
                    break;
                }
                File file2 = fileArrListFiles2[i];
                Intrinsics.checkNotNull(file2);
                if (Intrinsics.areEqual(FilesKt.getExtension(file2), "jpg") && file2.isFile() && (longOrNull = StringsKt.toLongOrNull(FilesKt.getNameWithoutExtension(file2))) != null) {
                    personalReplayFrame = new PersonalReplayFrame(longOrNull.longValue(), file2);
                }
                if (personalReplayFrame != null) {
                    arrayList2.add(personalReplayFrame);
                }
                i++;
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.wangzan101.mika.personal.PersonalReplayStore$readRecordings$lambda$12$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((PersonalReplayFrame) t).getAtMs()), Long.valueOf(((PersonalReplayFrame) t2).getAtMs()));
                }
            });
            if (listSortedWith.isEmpty()) {
                listSortedWith = null;
            }
            personalReplayFrame = listSortedWith != null ? TuplesKt.to(file.getName(), CollectionsKt.toMutableList((Collection) listSortedWith)) : null;
            if (personalReplayFrame != null) {
                arrayList.add(personalReplayFrame);
            }
        }
        return MapsKt.toMutableMap(MapsKt.toMap(arrayList));
    }
}
