package com.wangzan101.mika.files.ui;

import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.State;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ConversationSummary;
import com.wangzan101.mika.chat.FileLibrary;
import com.wangzan101.mika.chat.FileLibrarySnapshot;
import com.wangzan101.mika.chat.InputFileSource;
import com.wangzan101.mika.chat.LibraryFile;
import com.wangzan101.mika.chat.SharedFileSource;
import com.wangzan101.mika.chat.ui.ChatCopy;
import com.wangzan101.mika.chat.ui.ChatViewModel;
import com.wangzan101.mika.task.DeviceImportRecord;
import com.wangzan101.mika.task.DeviceImportStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lcom/wangzan101/mika/files/ui/LibraryLoaded;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$loaded$2$1", f = "FileLibraryScreen.kt", i = {}, l = {161}, m = "invokeSuspend", n = {}, s = {})
final class FileLibraryScreenKt$FileLibraryScreen$loaded$2$1 extends SuspendLambda implements Function2<ProduceStateScope<LibraryLoaded>, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<List<ConversationSummary>> $drafts$delegate;
    final /* synthetic */ DeviceImportStore $imports;
    final /* synthetic */ ConversationStore $store;
    final /* synthetic */ ChatViewModel $vm;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FileLibraryScreenKt$FileLibraryScreen$loaded$2$1(DeviceImportStore deviceImportStore, ConversationStore conversationStore, ChatViewModel chatViewModel, State<? extends List<ConversationSummary>> state, Continuation<? super FileLibraryScreenKt$FileLibraryScreen$loaded$2$1> continuation) {
        super(2, continuation);
        this.$imports = deviceImportStore;
        this.$store = conversationStore;
        this.$vm = chatViewModel;
        this.$drafts$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FileLibraryScreenKt$FileLibraryScreen$loaded$2$1 fileLibraryScreenKt$FileLibraryScreen$loaded$2$1 = new FileLibraryScreenKt$FileLibraryScreen$loaded$2$1(this.$imports, this.$store, this.$vm, this.$drafts$delegate, continuation);
        fileLibraryScreenKt$FileLibraryScreen$loaded$2$1.L$0 = obj;
        return fileLibraryScreenKt$FileLibraryScreen$loaded$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<LibraryLoaded> produceStateScope, Continuation<? super Unit> continuation) {
        return ((FileLibraryScreenKt$FileLibraryScreen$loaded$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$loaded$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: FileLibraryScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/files/ui/LibraryLoaded;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$loaded$2$1$1", f = "FileLibraryScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LibraryLoaded>, Object> {
        final /* synthetic */ State<List<ConversationSummary>> $drafts$delegate;
        final /* synthetic */ DeviceImportStore $imports;
        final /* synthetic */ ConversationStore $store;
        final /* synthetic */ ChatViewModel $vm;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(DeviceImportStore deviceImportStore, ConversationStore conversationStore, ChatViewModel chatViewModel, State<? extends List<ConversationSummary>> state, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$imports = deviceImportStore;
            this.$store = conversationStore;
            this.$vm = chatViewModel;
            this.$drafts$delegate = state;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$imports, this.$store, this.$vm, this.$drafts$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LibraryLoaded> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:49:0x018e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<DeviceImportRecord> listEmptyList;
            boolean z;
            Object next;
            LibraryRow libraryRow;
            Object next2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final ConversationStore conversationStore = this.$store;
            Function0 function0 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$loaded$2$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FileLibraryScreenKt$FileLibraryScreen$loaded$2$1.AnonymousClass1.invokeSuspend$lambda$0(conversationStore);
                }
            };
            final ChatViewModel chatViewModel = this.$vm;
            final ConversationStore conversationStore2 = this.$store;
            Function0 function1 = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$loaded$2$1$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FileLibraryScreenKt$FileLibraryScreen$loaded$2$1.AnonymousClass1.invokeSuspend$lambda$1(chatViewModel, conversationStore2);
                }
            };
            List<ConversationSummary> listFileLibraryScreen$lambda$23 = FileLibraryScreenKt.FileLibraryScreen$lambda$23(this.$drafts$delegate);
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listFileLibraryScreen$lambda$23, 10)), 16));
            for (ConversationSummary conversationSummary : listFileLibraryScreen$lambda$23) {
                Pair pair = TuplesKt.to(conversationSummary.getId(), ChatCopy.INSTANCE.plainTitle(conversationSummary.getTitle()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            final ConversationStore conversationStore3 = this.$store;
            LibraryLoadResult libraryLoadResultLoadLibraryData = FileLibraryScreenKt.loadLibraryData(function0, function1, linkedHashMap, new Function1() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$loaded$2$1$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return FileLibraryScreenKt$FileLibraryScreen$loaded$2$1.AnonymousClass1.invokeSuspend$lambda$3(conversationStore3, (String) obj2);
                }
            });
            try {
                listEmptyList = this.$imports.allRecords();
                z = false;
            } catch (Exception unused) {
                listEmptyList = CollectionsKt.emptyList();
                z = true;
            }
            FileLibrarySnapshot snapshot = libraryLoadResultLoadLibraryData.getSnapshot();
            List<LibraryFile> files = snapshot != null ? snapshot.getFiles() : null;
            if (files == null) {
                files = CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (LibraryFile libraryFile : files) {
                if (libraryFile instanceof LibraryFile.Input) {
                    LibraryFile.Input input = (LibraryFile.Input) libraryFile;
                    Iterator<T> it = input.getSources().iterator();
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (it.hasNext()) {
                            Long atMs = ((InputFileSource) next2).getSource().getAtMs();
                            long jLongValue = atMs != null ? atMs.longValue() : Long.MIN_VALUE;
                            do {
                                Object next3 = it.next();
                                Long atMs2 = ((InputFileSource) next3).getSource().getAtMs();
                                long jLongValue2 = atMs2 != null ? atMs2.longValue() : Long.MIN_VALUE;
                                if (jLongValue < jLongValue2) {
                                    next2 = next3;
                                    jLongValue = jLongValue2;
                                }
                            } while (it.hasNext());
                        }
                    } else {
                        next2 = null;
                    }
                    InputFileSource inputFileSource = (InputFileSource) next2;
                    if (inputFileSource != null) {
                        String strInputKey = LibrarySelection.INSTANCE.inputKey(inputFileSource.getSource().getConversationId(), input.getPath());
                        String name = input.getName();
                        String sizeLabel = inputFileSource.getSizeLabel();
                        Long latestAtMs = input.getLatestAtMs();
                        List<InputFileSource> sources = input.getSources();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sources, 10));
                        Iterator<T> it2 = sources.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((InputFileSource) it2.next()).getSource().getConversationId());
                        }
                        libraryRow = new LibraryRow(strInputKey, name, sizeLabel, latestAtMs, CollectionsKt.distinct(arrayList2), true, new LibraryFileHandle.Workspace(inputFileSource.getSource().getConversationId(), input.getPath()), inputFileSource.getSource(), false, 256, null);
                    } else {
                        libraryRow = null;
                    }
                } else {
                    if (!(libraryFile instanceof LibraryFile.Output)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    LibraryFile.Output output = (LibraryFile.Output) libraryFile;
                    Iterator<T> it3 = output.getSources().iterator();
                    if (it3.hasNext()) {
                        next = it3.next();
                        if (it3.hasNext()) {
                            Long atMs3 = ((SharedFileSource) next).getSource().getAtMs();
                            long jLongValue3 = atMs3 != null ? atMs3.longValue() : Long.MIN_VALUE;
                            do {
                                Object next4 = it3.next();
                                Long atMs4 = ((SharedFileSource) next4).getSource().getAtMs();
                                long jLongValue4 = atMs4 != null ? atMs4.longValue() : Long.MIN_VALUE;
                                if (jLongValue3 < jLongValue4) {
                                    next = next4;
                                    jLongValue3 = jLongValue4;
                                }
                            } while (it3.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    SharedFileSource sharedFileSource = (SharedFileSource) next;
                    if (sharedFileSource != null) {
                        String strOutputKey = LibrarySelection.INSTANCE.outputKey(sharedFileSource.getFile(), sharedFileSource.getSource());
                        String name2 = sharedFileSource.getFile().getName();
                        String strSizeLabel = ChatViewModel.INSTANCE.sizeLabel(sharedFileSource.getFile().getSize());
                        Long latestAtMs2 = output.getLatestAtMs();
                        List<SharedFileSource> sources2 = output.getSources();
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sources2, 10));
                        Iterator<T> it4 = sources2.iterator();
                        while (it4.hasNext()) {
                            arrayList3.add(((SharedFileSource) it4.next()).getSource().getConversationId());
                        }
                        libraryRow = new LibraryRow(strOutputKey, name2, strSizeLabel, latestAtMs2, CollectionsKt.distinct(arrayList3), false, new LibraryFileHandle.Exported(sharedFileSource.getFile()), sharedFileSource.getSource(), false, 256, null);
                    } else {
                        libraryRow = null;
                    }
                }
                if (libraryRow != null) {
                    arrayList.add(libraryRow);
                }
            }
            ArrayList arrayList4 = arrayList;
            List<DeviceImportRecord> list = listEmptyList;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (DeviceImportRecord deviceImportRecord : list) {
                arrayList5.add(new LibraryRow("device-import:" + deviceImportRecord.getId(), StringsKt.substringAfterLast$default(deviceImportRecord.getWorkspacePath(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), ChatViewModel.INSTANCE.sizeLabel(deviceImportRecord.getSize()), Boxing.boxLong(deviceImportRecord.getImportedAt()), CollectionsKt.listOf(deviceImportRecord.getConversationId()), true, new LibraryFileHandle.Workspace(deviceImportRecord.getConversationId(), deviceImportRecord.getWorkspacePath()), null, true));
            }
            List listPlus = CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList5);
            Map mutableMap = MapsKt.toMutableMap(libraryLoadResultLoadLibraryData.getTitles());
            for (DeviceImportRecord deviceImportRecord2 : list) {
                mutableMap.putIfAbsent(deviceImportRecord2.getConversationId(), deviceImportRecord2.getConversationId());
            }
            return new LibraryLoaded(CollectionsKt.sortedWith(listPlus, new Comparator() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$loaded$2$1$1$invokeSuspend$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Long at = ((LibraryRow) t2).getAt();
                    Long lValueOf = Long.valueOf(at != null ? at.longValue() : Long.MIN_VALUE);
                    Long at2 = ((LibraryRow) t).getAt();
                    return ComparisonsKt.compareValues(lValueOf, Long.valueOf(at2 != null ? at2.longValue() : Long.MIN_VALUE));
                }
            }), mutableMap, libraryLoadResultLoadLibraryData.getArchived(), libraryLoadResultLoadLibraryData.getPartial() || z, libraryLoadResultLoadLibraryData.getSnapshot() == null && z, libraryLoadResultLoadLibraryData.getProjectIds());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final FileLibrarySnapshot invokeSuspend$lambda$0(ConversationStore conversationStore) {
            return new FileLibrary(conversationStore).snapshot();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List invokeSuspend$lambda$1(ChatViewModel chatViewModel, ConversationStore conversationStore) {
            return chatViewModel.withDrafts(conversationStore.list(true));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invokeSuspend$lambda$3(ConversationStore conversationStore, String str) {
            String strTitle = conversationStore.title(str);
            if (strTitle != null) {
                return ChatCopy.INSTANCE.plainTitle(strTitle);
            }
            return null;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        ProduceStateScope produceStateScope2;
        LibraryLoaded libraryLoaded;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProduceStateScope produceStateScope3 = (ProduceStateScope) this.L$0;
                try {
                    this.L$0 = produceStateScope3;
                    this.L$1 = produceStateScope3;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$imports, this.$store, this.$vm, this.$drafts$delegate, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    produceStateScope2 = produceStateScope3;
                    obj = objWithContext;
                    produceStateScope = produceStateScope2;
                } catch (Exception unused) {
                    produceStateScope = produceStateScope3;
                    libraryLoaded = new LibraryLoaded(CollectionsKt.emptyList(), MapsKt.emptyMap(), SetsKt.emptySet(), false, true, null, 32, null);
                    produceStateScope2 = produceStateScope;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                produceStateScope2 = (ProduceStateScope) this.L$1;
                produceStateScope = (ProduceStateScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception unused2) {
                    libraryLoaded = new LibraryLoaded(CollectionsKt.emptyList(), MapsKt.emptyMap(), SetsKt.emptySet(), false, true, null, 32, null);
                    produceStateScope2 = produceStateScope;
                }
            }
            libraryLoaded = (LibraryLoaded) obj;
            produceStateScope2.setValue(libraryLoaded);
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        }
    }
}
