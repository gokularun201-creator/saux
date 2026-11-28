package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NoticeTurn.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\n\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\fJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/agent/NoticeTurn;", "", "<init>", "()V", "RUN_PREFIX", "", "isNotice", "", "t", "Lcom/wangzan101/mika/core/agent/Turn;", "tainted", "turns", "", "TAG", "Lkotlin/text/Regex;", "untrusted", "text", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeTurn {
    public static final String RUN_PREFIX = "notice:";
    public static final NoticeTurn INSTANCE = new NoticeTurn();
    private static final Regex TAG = new Regex("<\\s*/?\\s*untrusted", RegexOption.IGNORE_CASE);

    private NoticeTurn() {
    }

    public final boolean isNotice(Turn t) {
        Intrinsics.checkNotNullParameter(t, "t");
        String runId = t.getRunId();
        return runId != null && StringsKt.startsWith$default(runId, RUN_PREFIX, false, 2, (Object) null);
    }

    public final boolean tainted(List<Turn> turns) {
        Intrinsics.checkNotNullParameter(turns, "turns");
        List<Turn> list = turns;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (isNotice((Turn) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final String untrusted(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return Untrusted.INSTANCE.wrap(TAG.replace(text, "(untrusted"));
    }
}
