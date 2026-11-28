package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;

/* JADX INFO: compiled from: ExportContracts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\tJ\u0015\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportIds;", "", "<init>", "()V", "user", "Lcom/wangzan101/mika/core/export/ExportBlockId;", "turn", "", "user-SC3HOcA", "(I)Ljava/lang/String;", "steer", "index", "steer-a54qQ4c", "(II)Ljava/lang/String;", TaskService.EXTRA_ANSWER, "answer-SC3HOcA", "files", "files-SC3HOcA", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExportIds {
    public static final ExportIds INSTANCE = new ExportIds();

    private ExportIds() {
    }

    /* JADX INFO: renamed from: user-SC3HOcA, reason: not valid java name */
    public final String m7636userSC3HOcA(int turn) {
        return ExportBlockId.m7626constructorimpl("u" + turn);
    }

    /* JADX INFO: renamed from: steer-a54qQ4c, reason: not valid java name */
    public final String m7635steera54qQ4c(int turn, int index) {
        return ExportBlockId.m7626constructorimpl("m" + turn + "-" + index);
    }

    /* JADX INFO: renamed from: answer-SC3HOcA, reason: not valid java name */
    public final String m7633answerSC3HOcA(int turn) {
        return ExportBlockId.m7626constructorimpl("r" + turn);
    }

    /* JADX INFO: renamed from: files-SC3HOcA, reason: not valid java name */
    public final String m7634filesSC3HOcA(int turn) {
        return ExportBlockId.m7626constructorimpl("f" + turn);
    }
}
