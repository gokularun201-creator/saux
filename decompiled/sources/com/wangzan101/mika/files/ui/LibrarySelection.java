package com.wangzan101.mika.files.ui;

import com.wangzan101.mika.chat.FileSource;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LibrarySelection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\"\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u0010\u001a\u00020\u0005J(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013J(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibrarySelection;", "", "<init>", "()V", "inputKey", "", TerminalActivity.EXTRA_CONVERSATION, "path", "outputKey", "file", "Lcom/wangzan101/mika/chat/SharedFile;", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/chat/FileSource;", "toggle", "", UiStates.SELECTED, "key", "toggleAll", "visible", "", "prune", "", "valid", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibrarySelection {
    public static final int $stable = 0;
    public static final LibrarySelection INSTANCE = new LibrarySelection();

    private LibrarySelection() {
    }

    public final String inputKey(String conversationId, String path) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(path, "path");
        return "in:" + conversationId + ":" + path;
    }

    public final String outputKey(SharedFile file, FileSource source) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!StringsKt.isBlank(file.getUri())) {
            return "out:uri:" + file.getUri();
        }
        return "out:src:" + source.getConversationId() + ":" + source.getTurnIndex() + ":" + source.getRunId() + ":" + source.getSteerIndex() + ":" + file.getSavedAs() + ":" + file.getSize();
    }

    public final Set<String> toggle(Set<String> selected, String key) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(key, "key");
        return selected.contains(key) ? SetsKt.minus(selected, key) : SetsKt.plus(selected, key);
    }

    public final Set<String> toggleAll(Set<String> selected, List<String> visible) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(visible, "visible");
        Set set = CollectionsKt.toSet(visible);
        if (!set.isEmpty()) {
            Set set2 = set;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    if (!selected.contains((String) it.next())) {
                    }
                }
            }
            return SetsKt.minus((Set) selected, (Iterable) set2);
        }
        return SetsKt.plus((Set) selected, (Iterable) set);
    }

    public final Set<String> prune(Collection<String> selected, Collection<String> valid) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(valid, "valid");
        Set set = CollectionsKt.toSet(valid);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : selected) {
            if (set.contains((String) obj)) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }
}
