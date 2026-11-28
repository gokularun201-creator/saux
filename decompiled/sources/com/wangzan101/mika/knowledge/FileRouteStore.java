package com.wangzan101.mika.knowledge;

import android.content.Context;
import com.wangzan101.mika.core.assembly.TaskToolsKt;
import com.wangzan101.mika.core.learn.replay.Route;
import com.wangzan101.mika.core.learn.replay.RouteCodec;
import com.wangzan101.mika.core.learn.replay.RouteKt;
import com.wangzan101.mika.core.learn.replay.RouteStore;
import com.wangzan101.mika.core.learn.replay.RouteStoreKt;
import com.wangzan101.mika.core.tool.LegacyNames;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FileRouteStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002#$B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J&\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u001b\u001a\u00020\u0012H\u0016J\b\u0010\u001c\u001a\u00020\u0005H\u0016J*\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00102\u0018\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u001f0\u000fH\u0002J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0010H\u0002J\u001a\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u001f0\u000fH\u0002J\b\u0010\"\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/knowledge/FileRouteStore;", "Lcom/wangzan101/mika/core/learn/replay/RouteStore;", "dir", "Ljava/io/File;", "max", "", "legacy", "Lcom/wangzan101/mika/core/tool/LegacyNames;", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "<init>", "(Ljava/io/File;ILcom/wangzan101/mika/core/tool/LegacyNames;Lcom/wangzan101/mika/core/tool/ToolIndex;)V", "lock", "", McpCategory.ALL, "", "Lcom/wangzan101/mika/core/learn/replay/Route;", "put", "", "r", "putReplacing", "update", "id", "", "change", "Lkotlin/Function1;", "remove", "clear", "count", "putLocked", "existing", "Lkotlin/Pair;", "fileOf", "load", "pruneEmptyDirs", "Owner", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileRouteStore implements RouteStore {
    public static final String DIR = "routes";
    private static final String NO_PACKAGE = "_";
    private final File dir;
    private final LegacyNames legacy;
    private final Object lock;
    private final int max;
    private final ToolIndex tools;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex UNSAFE = new Regex("[^A-Za-z0-9._-]");

    /* JADX INFO: compiled from: FileRouteStore.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/knowledge/FileRouteStore$Owner;", "", FileRouteStore.DIR, "Lcom/wangzan101/mika/knowledge/FileRouteStore;", "getRoutes", "()Lcom/wangzan101/mika/knowledge/FileRouteStore;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Owner {
        FileRouteStore getRoutes();
    }

    public FileRouteStore(File dir, int i, LegacyNames legacy, ToolIndex tools) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(legacy, "legacy");
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.dir = dir;
        this.max = i;
        this.legacy = legacy;
        this.tools = tools;
        if (i <= 0) {
            throw new IllegalArgumentException("max must be positive".toString());
        }
        this.lock = new Object();
    }

    public /* synthetic */ FileRouteStore(File file, int i, LegacyNames legacyNames, ToolIndex toolIndex, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i2 & 2) != 0 ? 200 : i, (i2 & 4) != 0 ? TaskToolsKt.legacyNames() : legacyNames, (i2 & 8) != 0 ? TaskToolsKt.knownTools() : toolIndex);
    }

    @Override // com.wangzan101.mika.core.learn.replay.RouteStore
    public List<Route> all() {
        ArrayList arrayList;
        synchronized (this.lock) {
            List<Pair<File, Route>> listLoad = load();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLoad, 10));
            Iterator<T> it = listLoad.iterator();
            while (it.hasNext()) {
                arrayList2.add((Route) ((Pair) it.next()).getSecond());
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }

    @Override // com.wangzan101.mika.core.learn.replay.RouteStore
    public void put(Route r) {
        Intrinsics.checkNotNullParameter(r, "r");
        synchronized (this.lock) {
            putLocked(r, load());
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.core.learn.replay.RouteStore
    public void putReplacing(Route r) {
        Intrinsics.checkNotNullParameter(r, "r");
        synchronized (this.lock) {
            List<Pair<File, Route>> listLoad = load();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLoad) {
                if (Intrinsics.areEqual(((Route) ((Pair) obj).getSecond()).getTemplate(), r.getTemplate())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add((Route) ((Pair) it.next()).getSecond());
            }
            putLocked(RouteStoreKt.replacing(r, arrayList4), listLoad);
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (!Intrinsics.areEqual(((Route) ((Pair) obj2).getSecond()).getId(), r.getId())) {
                    arrayList5.add(obj2);
                }
            }
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                ((File) ((Pair) it2.next()).getFirst()).delete();
            }
            pruneEmptyDirs();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.core.learn.replay.RouteStore
    public void update(String id, Function1<? super Route, Route> change) {
        Object next;
        Route route;
        Route routeInvoke;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(change, "change");
        synchronized (this.lock) {
            List<Pair<File, Route>> listLoad = load();
            Iterator<T> it = listLoad.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Route) ((Pair) next).getSecond()).getId(), id));
            Pair pair = (Pair) next;
            if (pair != null && (route = (Route) pair.getSecond()) != null && (routeInvoke = change.invoke(route)) != null) {
                putLocked(routeInvoke, listLoad);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.core.learn.replay.RouteStore
    public void remove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            List<Pair<File, Route>> listLoad = load();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLoad) {
                if (Intrinsics.areEqual(((Route) ((Pair) obj).getSecond()).getId(), id)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((File) ((Pair) it.next()).getFirst()).delete();
            }
            pruneEmptyDirs();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.core.learn.replay.RouteStore
    public void clear() {
        synchronized (this.lock) {
            FilesKt.deleteRecursively(this.dir);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.core.learn.replay.RouteStore
    public int count() {
        int size;
        synchronized (this.lock) {
            size = load().size();
        }
        return size;
    }

    private final void putLocked(Route r, List<? extends Pair<? extends File, Route>> existing) throws IOException {
        byte[] bytes = RouteCodec.INSTANCE.encode(r).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (r.getSteps().size() > 60 || bytes.length > 65536) {
            throw new IllegalArgumentException(("route " + r.getId() + " too large").toString());
        }
        File fileFileOf = fileOf(r);
        File parentFile = fileFileOf.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = new File(fileFileOf.getParentFile(), fileFileOf.getName() + ".tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            FileOutputStream fileOutputStream2 = fileOutputStream;
            fileOutputStream2.write(bytes);
            fileOutputStream2.getFD().sync();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
            Files.move(file.toPath(), fileFileOf.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            List<? extends Pair<? extends File, Route>> list = existing;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Pair pair = (Pair) obj;
                if (Intrinsics.areEqual(((Route) pair.getSecond()).getId(), r.getId()) && !Intrinsics.areEqual(((File) pair.getFirst()).getAbsoluteFile(), fileFileOf.getAbsoluteFile())) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((File) ((Pair) it.next()).getFirst()).delete();
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (!Intrinsics.areEqual(((Route) ((Pair) obj2).getSecond()).getId(), r.getId())) {
                    arrayList2.add(obj2);
                }
            }
            List listPlus = CollectionsKt.plus((Collection<? extends Pair>) arrayList2, TuplesKt.to(fileFileOf, r));
            Iterator it2 = CollectionsKt.take(CollectionsKt.sortedWith(listPlus, new Comparator() { // from class: com.wangzan101.mika.knowledge.FileRouteStore$putLocked$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((Route) ((Pair) t).getSecond()).getLastUsedMs()), Long.valueOf(((Route) ((Pair) t2).getSecond()).getLastUsedMs()));
                }
            }), RangesKt.coerceAtLeast(listPlus.size() - this.max, 0)).iterator();
            while (it2.hasNext()) {
                ((File) ((Pair) it2.next()).getFirst()).delete();
            }
            pruneEmptyDirs();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    private final File fileOf(Route r) {
        File file = this.dir;
        Companion companion = INSTANCE;
        String str = (String) CollectionsKt.firstOrNull((List) r.getPackages());
        if (str == null) {
            str = NO_PACKAGE;
        }
        return new File(new File(file, companion.safe(str)), companion.safe(r.getId()) + ".json");
    }

    private final List<Pair<File, Route>> load() {
        ArrayList arrayListEmptyList;
        List<File> listEmptyList;
        Pair pair;
        File[] fileArrListFiles = this.dir.listFiles();
        if (fileArrListFiles == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    arrayList.add(file);
                }
            }
            arrayListEmptyList = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayListEmptyList.iterator();
        while (it.hasNext()) {
            File[] fileArrListFiles2 = ((File) it.next()).listFiles();
            if (fileArrListFiles2 == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (File file2 : fileArrListFiles2) {
                    if (file2.isFile()) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (StringsKt.endsWith$default(name, ".json", false, 2, (Object) null)) {
                            arrayList3.add(file2);
                        }
                    }
                }
                listEmptyList = arrayList3;
            }
            ArrayList arrayList4 = new ArrayList();
            for (File file3 : listEmptyList) {
                try {
                    RouteCodec routeCodec = RouteCodec.INSTANCE;
                    Intrinsics.checkNotNull(file3);
                    pair = TuplesKt.to(file3, RouteKt.withCurrentToolNames(routeCodec.decode(FilesKt.readText$default(file3, null, 1, null)), this.legacy, this.tools));
                } catch (Exception unused) {
                    file3.delete();
                    pair = null;
                }
                if (pair != null) {
                    arrayList4.add(pair);
                }
            }
            CollectionsKt.addAll(arrayList2, arrayList4);
        }
        return arrayList2;
    }

    private final void pruneEmptyDirs() {
        String[] list;
        File[] fileArrListFiles = this.dir.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isDirectory() && (list = file.list()) != null && list.length == 0) {
                    arrayList.add(file);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
    }

    /* JADX INFO: compiled from: FileRouteStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/knowledge/FileRouteStore$Companion;", "", "<init>", "()V", "DIR", "", "NO_PACKAGE", "UNSAFE", "Lkotlin/text/Regex;", "safe", "s", "create", "Lcom/wangzan101/mika/knowledge/FileRouteStore;", "context", "Landroid/content/Context;", "shared", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String safe(String s) {
            String strReplace = FileRouteStore.UNSAFE.replace(s, FileRouteStore.NO_PACKAGE);
            if (strReplace.length() == 0) {
                strReplace = FileRouteStore.NO_PACKAGE;
            }
            String str = strReplace;
            return (Intrinsics.areEqual(str, ".") || Intrinsics.areEqual(str, "..")) ? FileRouteStore.NO_PACKAGE : str;
        }

        public final FileRouteStore create(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new FileRouteStore(new File(context.getApplicationContext().getFilesDir(), FileRouteStore.DIR), 0, null, null, 14, null);
        }

        public final FileRouteStore shared(Context context) {
            FileRouteStore routes;
            Intrinsics.checkNotNullParameter(context, "context");
            Object applicationContext = context.getApplicationContext();
            Owner owner = applicationContext instanceof Owner ? (Owner) applicationContext : null;
            if (owner == null || (routes = owner.getRoutes()) == null) {
                throw new IllegalStateException(("the Application (" + context.getApplicationContext().getClass().getName() + ") must implement FileRouteStore.Owner to give the route store").toString());
            }
            return routes;
        }
    }
}
