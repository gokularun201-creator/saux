package com.wangzan101.mika.core.personal;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonalAgent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/personal/PersonalSystemException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "systemType", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSystemType", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PersonalSystemException extends IllegalArgumentException {
    private final String systemType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalSystemException(String systemType, String message) {
        super(message);
        Intrinsics.checkNotNullParameter(systemType, "systemType");
        Intrinsics.checkNotNullParameter(message, "message");
        this.systemType = systemType;
    }

    public final String getSystemType() {
        return this.systemType;
    }
}
