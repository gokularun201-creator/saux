package com.wangzan101.mika.settings;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.proactive.ProactiveCall;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReasoningOptions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ:\u0010\r\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/settings/ProactiveModelSetup;", "", "<init>", "()V", "CAP", "", "CAP_THINKING", "RANK", "", "", "lowestDeclared", "options", "Lcom/wangzan101/mika/settings/ReasoningOptions;", "of", "Lkotlin/Pair;", "adapter", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "roleEffort", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/core/proactive/ProactiveCall;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProactiveModelSetup {
    public static final int CAP = 2400;
    public static final int CAP_THINKING = 4096;
    public static final ProactiveModelSetup INSTANCE = new ProactiveModelSetup();
    private static final List<String> RANK = CollectionsKt.listOf((Object[]) new String[]{ProviderStore.USE_NONE, "minimal", "low", "medium", "high", "xhigh", "max"});
    public static final int $stable = 8;

    private ProactiveModelSetup() {
    }

    public final String lowestDeclared(ReasoningOptions options) {
        List<String> levels;
        Object next = null;
        if (options == null) {
            return null;
        }
        if (!options.getFromProvider()) {
            options = null;
        }
        if (options == null || (levels = options.getLevels()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : levels) {
            if (RANK.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        List<String> list = RANK;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iIndexOf = list.indexOf((String) next);
                do {
                    Object next2 = it.next();
                    int iIndexOf2 = list.indexOf((String) next2);
                    if (iIndexOf > iIndexOf2) {
                        next = next2;
                        iIndexOf = iIndexOf2;
                    }
                } while (it.hasNext());
            }
        }
        return (String) next;
    }

    public final Pair<String, Integer> of(ProviderConfig.Kind adapter, ReasoningOptions options, String roleEffort, ProactiveCall call) {
        Integer num;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(call, "call");
        String strLowestDeclared = lowestDeclared(options);
        if (strLowestDeclared != null) {
            roleEffort = strLowestDeclared;
        }
        boolean z = Intrinsics.areEqual(roleEffort, ProviderStore.USE_NONE) || (adapter == ProviderConfig.Kind.Anthropic && roleEffort == null);
        if (call.getLong()) {
            num = null;
        } else if (z) {
            num = 2400;
        } else {
            num = 4096;
        }
        return TuplesKt.to(roleEffort, num);
    }
}
