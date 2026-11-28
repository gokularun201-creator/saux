package com.wangzan101.mika.chat;

import com.wangzan101.mika.core.agent.AttachedPage;
import com.wangzan101.mika.core.agent.AttachmentLines;
import com.wangzan101.mika.core.agent.QuoteMessage;
import com.wangzan101.mika.core.agent.Turn;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FileLibrary.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/chat/FileLibrary;", "", "conversations", "Lcom/wangzan101/mika/chat/ConversationStore;", "<init>", "(Lcom/wangzan101/mika/chat/ConversationStore;)V", "list", "", "Lcom/wangzan101/mika/chat/LibraryFile;", "snapshot", "Lcom/wangzan101/mika/chat/FileLibrarySnapshot;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileLibrary {
    public static final int $stable = 8;
    private final ConversationStore conversations;

    public FileLibrary(ConversationStore conversations) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        this.conversations = conversations;
    }

    public final List<LibraryFile> list() {
        return snapshot().getFiles();
    }

    public final FileLibrarySnapshot snapshot() {
        ConversationStore.RecordsSnapshot recordsSnapshotAllRecords$app_release = this.conversations.allRecords$app_release();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Pair<String, List<Pair<Turn, List<SharedFile>>>> pair : recordsSnapshotAllRecords$app_release.getConversations()) {
            String strComponent1 = pair.component1();
            int i = 0;
            for (Object obj : pair.component2()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair2 = (Pair) obj;
                Turn turn = (Turn) pair2.component1();
                List<SharedFile> list = (List) pair2.component2();
                FileSource fileSource = fileSource;
                FileSource fileSource2 = new FileSource(strComponent1, i, turn.getRunId(), turn.getAtMs(), null, 16, null);
                int i3 = 0;
                for (Object obj2 : CollectionsKt.plus((Collection) CollectionsKt.listOf(turn.getUserText()), (Iterable) turn.getSteers())) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) obj2;
                    FileSource fileSourceCopy$default = FileSource.copy$default(fileSource, null, 0, null, null, i3 == 0 ? null : Integer.valueOf(i3 - 1), 15, null);
                    for (Pair pair3 : CollectionsKt.distinct(AttachmentLines.INSTANCE.parse(QuoteMessage.INSTANCE.words(AttachedPage.INSTANCE.words(str))).getFiles())) {
                        String str2 = (String) pair3.component1();
                        InputFileSource inputFileSource = new InputFileSource(fileSourceCopy$default, (String) pair3.component2());
                        Pair pair4 = TuplesKt.to(strComponent1, str2);
                        Integer num = (Integer) linkedHashMap2.get(pair4);
                        if (num == null) {
                            linkedHashMap2.put(pair4, Integer.valueOf(arrayList.size()));
                            arrayList.add(new LibraryFile.Input(str2, CollectionsKt.listOf(inputFileSource)));
                        } else {
                            Object obj3 = arrayList.get(num.intValue());
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.wangzan101.mika.chat.LibraryFile.Input");
                            LibraryFile.Input input = (LibraryFile.Input) obj3;
                            arrayList.set(num.intValue(), LibraryFile.Input.copy$default(input, null, CollectionsKt.plus((Collection<? extends InputFileSource>) input.getSources(), inputFileSource), 1, null));
                        }
                    }
                    i3 = i4;
                }
                for (SharedFile sharedFile : list) {
                    FileSource fileSource3 = fileSource;
                    SharedFileSource sharedFileSource = new SharedFileSource(fileSource3, sharedFile);
                    String uri = sharedFile.getUri();
                    if (StringsKt.isBlank(uri)) {
                        uri = null;
                    }
                    Integer num2 = uri != null ? (Integer) linkedHashMap.get(uri) : null;
                    if (num2 == null) {
                        if (uri != null) {
                            linkedHashMap.put(uri, Integer.valueOf(arrayList.size()));
                        }
                        arrayList.add(new LibraryFile.Output(CollectionsKt.listOf(sharedFileSource)));
                    } else {
                        Object obj4 = arrayList.get(num2.intValue());
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.wangzan101.mika.chat.LibraryFile.Output");
                        LibraryFile.Output output = (LibraryFile.Output) obj4;
                        arrayList.set(num2.intValue(), output.copy(CollectionsKt.plus((Collection<? extends SharedFileSource>) output.getSources(), sharedFileSource)));
                    }
                    fileSource = fileSource3;
                }
                i = i2;
            }
        }
        return new FileLibrarySnapshot(arrayList, recordsSnapshotAllRecords$app_release.getHasReadFailures());
    }
}
