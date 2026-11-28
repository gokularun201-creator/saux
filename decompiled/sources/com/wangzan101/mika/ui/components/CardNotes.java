package com.wangzan101.mika.ui.components;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Surfaces.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b\u0011R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/ui/components/CardNotes;", "", "<init>", "()V", "items", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "Lcom/wangzan101/mika/ui/components/CardNotes$Note;", "getItems$app_release", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "icons", "getIcons$app_release", "hideIcons", "", "getHideIcons$app_release", "()Z", "footnote", "", "footnote$app_release", "Note", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CardNotes {
    public static final int $stable = 0;
    private final SnapshotStateMap<Object, Note> items = SnapshotStateKt.mutableStateMapOf();
    private final SnapshotStateMap<Object, Object> icons = SnapshotStateKt.mutableStateMapOf();

    /* JADX INFO: compiled from: Surfaces.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/ui/components/CardNotes$Note;", "", TerminalActivity.EXTRA_TITLE, "", "text", UiStates.SELECTED, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getTitle", "()Ljava/lang/String;", "getText", "getSelected", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Note {
        public static final int $stable = 0;
        private final Boolean selected;
        private final String text;
        private final String title;

        public Note(String title, String text, Boolean bool) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            this.title = title;
            this.text = text;
            this.selected = bool;
        }

        public final Boolean getSelected() {
            return this.selected;
        }

        public final String getText() {
            return this.text;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public final SnapshotStateMap<Object, Note> getItems$app_release() {
        return this.items;
    }

    public final SnapshotStateMap<Object, Object> getIcons$app_release() {
        return this.icons;
    }

    public final boolean getHideIcons$app_release() {
        List list = CollectionsKt.toList(this.icons.values());
        if (list.size() < 2) {
            return false;
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(list);
        if (listFilterNotNull.isEmpty()) {
            return false;
        }
        if (listFilterNotNull.size() >= list.size()) {
            final List list2 = listFilterNotNull;
            Collection collectionValues = GroupingKt.eachCount(new Grouping<Object, Object>() { // from class: com.wangzan101.mika.ui.components.CardNotes$special$$inlined$groupingBy$1
                @Override // kotlin.collections.Grouping
                public Object keyOf(Object element) {
                    return element;
                }

                @Override // kotlin.collections.Grouping
                public Iterator<Object> sourceIterator() {
                    return list2.iterator();
                }
            }).values();
            if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                return false;
            }
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() >= 3) {
                }
            }
            return false;
        }
        return true;
    }

    public final String footnote$app_release() {
        Object next;
        List list = CollectionsKt.toList(this.items.values());
        if (list.isEmpty()) {
            return null;
        }
        List list2 = list;
        Iterator it = list2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual((Object) ((Note) next).getSelected(), (Object) true));
        Note note = (Note) next;
        if (note != null) {
            return note.getText();
        }
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((Note) it2.next()).getSelected() != null) {
                    return null;
                }
            }
        }
        return list.size() == 1 ? ((Note) list.get(0)).getText() : CollectionsKt.joinToString$default(list2, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.ui.components.CardNotes$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CardNotes.footnote$lambda$5((CardNotes.Note) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence footnote$lambda$5(Note it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTitle() + ":" + it.getText();
    }
}
