package com.wangzan101.mika.core.agent;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: TaskState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/agent/FailKind;", "", "<init>", "(Ljava/lang/String;I)V", "GaveUp", ExifInterface.TAG_MODEL, "Guard", "StepLimit", "TokenLimit", "TimeLimit", "Environment", "Interrupted", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum FailKind {
    GaveUp,
    Model,
    Guard,
    StepLimit,
    TokenLimit,
    TimeLimit,
    Environment,
    Interrupted;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<FailKind> getEntries() {
        return $ENTRIES;
    }
}
