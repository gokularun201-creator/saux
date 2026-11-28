package com.wangzan101.mika.chat;

import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationCall.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¨\u0006\u0004"}, d2 = {"upsert", "", "Lcom/wangzan101/mika/chat/ConversationCall;", NotificationCompat.CATEGORY_CALL, "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ConversationCallKt {
    public static final List<ConversationCall> upsert(List<ConversationCall> list, ConversationCall call) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(call, "call");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((ConversationCall) obj).getId(), call.getId())) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.sortedWith(CollectionsKt.plus((Collection<? extends ConversationCall>) arrayList, call), new Comparator() { // from class: com.wangzan101.mika.chat.ConversationCallKt$upsert$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((ConversationCall) t).getStartMs()), Long.valueOf(((ConversationCall) t2).getStartMs()));
            }
        });
    }
}
