package com.wangzan101.mika.personal;

import com.wangzan101.mika.core.learn.memory.MemoryContext;
import com.wangzan101.mika.core.learn.memory.MemoryItem;
import com.wangzan101.mika.core.learn.memory.MemoryStatus;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonalRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a \u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"personalMemoryText", "", "items", "", "Lcom/wangzan101/mika/core/learn/memory/MemoryItem;", "max", "", "PERSONAL_INFERRED_MARK", "PERSONAL_MEMORY_ITEMS", "PERSONAL_MEMORY_CHARS", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PersonalRuntimeKt {
    public static final String PERSONAL_INFERRED_MARK = "(Mika 自己归纳的,不是用户说的)";
    private static final int PERSONAL_MEMORY_CHARS = 6500;
    private static final int PERSONAL_MEMORY_ITEMS = 40;

    public static /* synthetic */ String personalMemoryText$default(List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = PERSONAL_MEMORY_CHARS;
        }
        return personalMemoryText(list, i);
    }

    public static final String personalMemoryText(List<MemoryItem> items, int i) {
        Intrinsics.checkNotNullParameter(items, "items");
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (((MemoryItem) obj).getStatus() == MemoryStatus.active) {
                arrayList.add(obj);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.wangzan101.mika.personal.PersonalRuntimeKt$personalMemoryText$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Boolean.valueOf(((MemoryItem) t2).getPinned()), Boolean.valueOf(((MemoryItem) t).getPinned()));
            }
        };
        for (MemoryItem memoryItem : CollectionsKt.take(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.personal.PersonalRuntimeKt$personalMemoryText$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Long.valueOf(((MemoryItem) t2).getUpdatedAt()), Long.valueOf(((MemoryItem) t).getUpdatedAt()));
            }
        }), 40)) {
            boolean zAreEqual = Intrinsics.areEqual(memoryItem.getSource().getType(), MemoryContext.INFERRED);
            String content = memoryItem.getContent();
            if (zAreEqual) {
                content = PERSONAL_INFERRED_MARK + content;
            }
            if (sb.length() + content.length() + 1 > i) {
                break;
            }
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append(content);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
