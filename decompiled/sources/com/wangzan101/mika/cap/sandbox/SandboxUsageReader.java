package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.chat.ConversationSummary;
import com.wangzan101.mika.chat.Project;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SandboxUsage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0005\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00060\u0005\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ.\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001c2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/SandboxUsageReader;", "", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "conversations", "Lkotlin/Function0;", "", "Lcom/wangzan101/mika/chat/ConversationSummary;", "active", "", "", "projects", "Lcom/wangzan101/mika/chat/Project;", "resolveWorkspace", "Lkotlin/Function1;", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "<init>", "(Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "read", "Lcom/wangzan101/mika/cap/sandbox/SandboxUsage;", "clear", "", "dirName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "busyDirs", "", "convList", "projIds", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxUsageReader {
    public static final int $stable = 8;
    private final Function0<Collection<String>> active;
    private final Function0<List<ConversationSummary>> conversations;
    private final SandboxDirs dirs;
    private final Function0<List<Project>> projects;
    private final Function1<String, WorkspaceKey> resolveWorkspace;

    /* JADX WARN: Multi-variable type inference failed */
    public SandboxUsageReader(SandboxDirs dirs, Function0<? extends List<ConversationSummary>> conversations, Function0<? extends Collection<String>> active, Function0<? extends List<Project>> projects, Function1<? super String, ? extends WorkspaceKey> function1) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(active, "active");
        Intrinsics.checkNotNullParameter(projects, "projects");
        this.dirs = dirs;
        this.conversations = conversations;
        this.active = active;
        this.projects = projects;
        this.resolveWorkspace = function1;
    }

    public /* synthetic */ SandboxUsageReader(SandboxDirs sandboxDirs, Function0 function0, Function0 function1, Function0 function2, Function1 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sandboxDirs, function0, function1, (i & 8) != 0 ? new Function0() { // from class: com.wangzan101.mika.cap.sandbox.SandboxUsageReader$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CollectionsKt.emptyList();
            }
        } : function2, (i & 16) != 0 ? null : function3);
    }

    public final SandboxUsage read() throws IOException {
        WorkspaceUsage workspaceUsage;
        List<Project> listInvoke = this.projects.invoke();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listInvoke, 10));
        Iterator<T> it = listInvoke.iterator();
        while (it.hasNext()) {
            arrayList.add(((Project) it.next()).getId());
        }
        Set<String> set = CollectionsKt.toSet(arrayList);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listInvoke, 10)), 16));
        for (Object obj : listInvoke) {
            linkedHashMap.put(this.dirs.workspace(new WorkspaceKey.Project(((Project) obj).getId())).getName(), obj);
        }
        List<ConversationSummary> listInvoke2 = this.conversations.invoke();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listInvoke2) {
            ConversationSummary conversationSummary = (ConversationSummary) obj2;
            if (conversationSummary.getProjectId() == null || !set.contains(conversationSummary.getProjectId())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = arrayList2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList3, 10)), 16));
        for (Object obj3 : arrayList3) {
            linkedHashMap2.put(this.dirs.workspace(new WorkspaceKey.Conversation(((ConversationSummary) obj3).getId())).getName(), obj3);
        }
        Set<String> setBusyDirs = busyDirs(listInvoke2, set);
        File[] fileArrListFiles = this.dirs.getWork().listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList4 = new ArrayList();
        for (File file : fileArrListFiles) {
            if (!Files.isSymbolicLink(file.toPath()) && file.isDirectory()) {
                arrayList4.add(file);
            }
        }
        ArrayList<File> arrayList5 = arrayList4;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        for (File file2 : arrayList5) {
            Project project = (Project) linkedHashMap.get(file2.getName());
            if (project != null) {
                String name = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String name2 = project.getName();
                AndroidSandbox.Companion companion = AndroidSandbox.INSTANCE;
                Path path = file2.toPath();
                Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
                workspaceUsage = new WorkspaceUsage(name, null, name2, companion.treeBytes$app_release(path), setBusyDirs.contains(file2.getName()), project.getId());
            } else {
                ConversationSummary conversationSummary2 = (ConversationSummary) linkedHashMap2.get(file2.getName());
                String name3 = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                String id = conversationSummary2 != null ? conversationSummary2.getId() : null;
                String title = conversationSummary2 != null ? conversationSummary2.getTitle() : null;
                AndroidSandbox.Companion companion2 = AndroidSandbox.INSTANCE;
                Path path2 = file2.toPath();
                Intrinsics.checkNotNullExpressionValue(path2, "toPath(...)");
                workspaceUsage = new WorkspaceUsage(name3, id, title, companion2.treeBytes$app_release(path2), setBusyDirs.contains(file2.getName()), null, 32, null);
            }
            arrayList6.add(workspaceUsage);
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList6, new Comparator() { // from class: com.wangzan101.mika.cap.sandbox.SandboxUsageReader$read$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((WorkspaceUsage) t2).getBytes()), Long.valueOf(((WorkspaceUsage) t).getBytes()));
            }
        });
        AndroidSandbox.Companion companion3 = AndroidSandbox.INSTANCE;
        Path path3 = this.dirs.getRootfs().toPath();
        Intrinsics.checkNotNullExpressionValue(path3, "toPath(...)");
        long jTreeBytes$app_release = companion3.treeBytes$app_release(path3);
        AndroidSandbox.Companion companion4 = AndroidSandbox.INSTANCE;
        Path path4 = this.dirs.getSkills().toPath();
        Intrinsics.checkNotNullExpressionValue(path4, "toPath(...)");
        return new SandboxUsage(jTreeBytes$app_release, companion4.treeBytes$app_release(path4), listSortedWith);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.SandboxUsageReader$clear$2, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxUsage.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.SandboxUsageReader$clear$2", f = "SandboxUsage.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $dirName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$dirName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SandboxUsageReader.this.new AnonymousClass2(this.$dirName, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (SandboxUsageReader.busyDirs$default(SandboxUsageReader.this, null, null, 3, null).contains(this.$dirName)) {
                    return Boxing.boxBoolean(false);
                }
                this.label = 1;
                if (SandboxUsageReader.this.dirs.deleteWorkDir(this.$dirName, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(true);
        }
    }

    public final Object clear(String str, Continuation<? super Boolean> continuation) {
        return this.dirs.exclusiveWrite(new AnonymousClass2(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.SandboxUsageReader$clearAll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SandboxUsage.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.SandboxUsageReader$clearAll$2", f = "SandboxUsage.kt", i = {0}, l = {78}, m = "invokeSuspend", n = {"busy"}, s = {"I$0"})
    static final class C10002 extends SuspendLambda implements Function1<Continuation<? super Integer>, Object> {
        int I$0;
        Object L$0;
        int label;

        C10002(Continuation<? super C10002> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SandboxUsageReader.this.new C10002(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Integer> continuation) {
            return ((C10002) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x005c  */
        /* JADX WARN: Code duplicated, block: B:23:0x0070 A[LOOP:0: B:19:0x0056->B:23:0x0070, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:27:0x0091 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:37:0x007a A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008f -> B:28:0x0092). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 1
                if (r1 == 0) goto L21
                if (r1 != r2) goto L19
                int r1 = r7.I$0
                java.lang.Object r3 = r7.L$0
                java.util.Iterator r3 = (java.util.Iterator) r3
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L16
                goto L92
            L16:
                r8 = move-exception
                goto L99
            L19:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L21:
                kotlin.ResultKt.throwOnFailure(r8)
                com.wangzan101.mika.cap.sandbox.SandboxUsageReader r8 = com.wangzan101.mika.cap.sandbox.SandboxUsageReader.this
                com.wangzan101.mika.cap.sandbox.SandboxDirs r8 = com.wangzan101.mika.cap.sandbox.SandboxUsageReader.access$getDirs$p(r8)
                java.io.File r8 = r8.getWork()
                java.io.File[] r8 = r8.listFiles()
                r1 = 0
                if (r8 != 0) goto L37
                java.io.File[] r8 = new java.io.File[r1]
            L37:
                java.util.ArrayList r3 = new java.util.ArrayList
                int r4 = r8.length
                r3.<init>(r4)
                java.util.Collection r3 = (java.util.Collection) r3
                int r4 = r8.length
                r5 = r1
            L41:
                if (r5 >= r4) goto L4f
                r6 = r8[r5]
                java.lang.String r6 = r6.getName()
                r3.add(r6)
                int r5 = r5 + 1
                goto L41
            L4f:
                java.util.List r3 = (java.util.List) r3
                java.util.Iterator r8 = r3.iterator()
                r3 = r8
            L56:
                boolean r8 = r3.hasNext()
                if (r8 == 0) goto La7
                java.lang.Object r8 = r3.next()
                java.lang.String r8 = (java.lang.String) r8
                com.wangzan101.mika.cap.sandbox.SandboxUsageReader r4 = com.wangzan101.mika.cap.sandbox.SandboxUsageReader.this
                r5 = 3
                r6 = 0
                java.util.Set r4 = com.wangzan101.mika.cap.sandbox.SandboxUsageReader.busyDirs$default(r4, r6, r6, r5, r6)
                boolean r4 = r4.contains(r8)
                if (r4 == 0) goto L7a
                int r8 = r1 + 1
                java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                java.io.Serializable r1 = (java.io.Serializable) r1
                r1 = r8
                goto L56
            L7a:
                com.wangzan101.mika.cap.sandbox.SandboxUsageReader r4 = com.wangzan101.mika.cap.sandbox.SandboxUsageReader.this
                kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L16
                com.wangzan101.mika.cap.sandbox.SandboxDirs r4 = com.wangzan101.mika.cap.sandbox.SandboxUsageReader.access$getDirs$p(r4)     // Catch: java.lang.Throwable -> L16
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: java.lang.Throwable -> L16
                r7.L$0 = r3     // Catch: java.lang.Throwable -> L16
                r7.I$0 = r1     // Catch: java.lang.Throwable -> L16
                r7.label = r2     // Catch: java.lang.Throwable -> L16
                java.lang.Object r8 = r4.deleteWorkDir(r8, r7)     // Catch: java.lang.Throwable -> L16
                if (r8 != r0) goto L92
                return r0
            L92:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L16
                java.lang.Object r8 = kotlin.Result.m9749constructorimpl(r8)     // Catch: java.lang.Throwable -> L16
                goto La3
            L99:
                kotlin.Result$Companion r4 = kotlin.Result.INSTANCE
                java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
                java.lang.Object r8 = kotlin.Result.m9749constructorimpl(r8)
            La3:
                kotlin.Result.m9748boximpl(r8)
                goto L56
            La7:
                java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.sandbox.SandboxUsageReader.C10002.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object clearAll(Continuation<? super Integer> continuation) {
        return this.dirs.exclusiveWrite(new C10002(null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Set busyDirs$default(SandboxUsageReader sandboxUsageReader, List list, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            list = (List) sandboxUsageReader.conversations.invoke();
        }
        if ((i & 2) != 0) {
            List<Project> listInvoke = sandboxUsageReader.projects.invoke();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listInvoke, 10));
            Iterator<T> it = listInvoke.iterator();
            while (it.hasNext()) {
                arrayList.add(((Project) it.next()).getId());
            }
            set = CollectionsKt.toSet(arrayList);
        }
        return sandboxUsageReader.busyDirs(list, set);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00c2  */
    private final Set<String> busyDirs(List<ConversationSummary> convList, Set<String> projIds) {
        WorkspaceKey conversation;
        Function1<String, WorkspaceKey> function1 = this.resolveWorkspace;
        if (function1 != null) {
            Collection<String> collectionInvoke = this.active.invoke();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionInvoke, 10));
            Iterator<T> it = collectionInvoke.iterator();
            while (it.hasNext()) {
                arrayList.add(this.dirs.workspace(function1.invoke((String) it.next())).getName());
            }
            return CollectionsKt.toSet(arrayList);
        }
        List<ConversationSummary> list = convList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (ConversationSummary conversationSummary : list) {
            Pair pair = TuplesKt.to(conversationSummary.getId(), conversationSummary.getProjectId());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Collection<String> collectionInvoke2 = this.active.invoke();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionInvoke2, 10));
        for (String str : collectionInvoke2) {
            String str2 = (String) linkedHashMap.get(str);
            if (str2 == null) {
                conversation = new WorkspaceKey.Conversation(str);
            } else {
                if (!projIds.contains(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    conversation = new WorkspaceKey.Project(str2);
                } else {
                    conversation = new WorkspaceKey.Conversation(str);
                }
            }
            arrayList2.add(this.dirs.workspace(conversation).getName());
        }
        return CollectionsKt.toSet(arrayList2);
    }
}
