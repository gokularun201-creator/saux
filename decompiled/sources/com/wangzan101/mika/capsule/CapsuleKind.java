package com.wangzan101.mika.capsule;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: CapsuleModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleKind;", "", "<init>", "(Ljava/lang/String;I)V", "HandedOver", "NeedTakeover", "NeedConfirm", "NeedAnswer", "NeedStep", "Held", "Running", "Done", "Failed", "Cancelled", "KeptPage", "Notice", "Idle", "needsYou", "", "getNeedsYou", "()Z", "active", "getActive", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CapsuleKind {
    HandedOver,
    NeedTakeover,
    NeedConfirm,
    NeedAnswer,
    NeedStep,
    Held,
    Running,
    Done,
    Failed,
    Cancelled,
    KeptPage,
    Notice,
    Idle;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<CapsuleKind> getEntries() {
        return $ENTRIES;
    }

    public final boolean getNeedsYou() {
        return this == NeedTakeover || this == NeedConfirm || this == NeedAnswer || this == NeedStep;
    }

    public final boolean getActive() {
        return (this == Done || this == Failed || this == Cancelled || this == KeptPage || this == Notice || this == Idle) ? false : true;
    }
}
