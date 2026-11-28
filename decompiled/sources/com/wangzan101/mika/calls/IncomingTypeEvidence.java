package com.wangzan101.mika.calls;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IncomingCallType.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/calls/IncomingTypeEvidence;", "", "<init>", "()V", "key", "", "types", "", "Lcom/wangzan101/mika/calls/IncomingCallType;", "accept", "", "number", "displayedNumbers", "", "labels", "typeFor", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IncomingTypeEvidence {
    public static final int $stable = 8;
    private String key;
    private final Set<IncomingCallType> types = new LinkedHashSet();

    public final boolean accept(String number, Set<String> displayedNumbers, Set<? extends IncomingCallType> labels) {
        Intrinsics.checkNotNullParameter(displayedNumbers, "displayedNumbers");
        Intrinsics.checkNotNullParameter(labels, "labels");
        String strIncomingMatchKey = CallPolicy.INSTANCE.incomingMatchKey(number);
        if (strIncomingMatchKey == null || !Intrinsics.areEqual(CollectionsKt.singleOrNull(displayedNumbers), strIncomingMatchKey) || labels.isEmpty()) {
            return false;
        }
        String str = this.key;
        if (str != null && !Intrinsics.areEqual(str, strIncomingMatchKey)) {
            return false;
        }
        this.key = strIncomingMatchKey;
        return this.types.addAll(labels);
    }

    public final IncomingCallType typeFor(String number) {
        IncomingCallType incomingCallType = (IncomingCallType) CollectionsKt.singleOrNull(this.types);
        if (incomingCallType == null || !Intrinsics.areEqual(this.key, CallPolicy.INSTANCE.incomingMatchKey(number))) {
            return null;
        }
        return incomingCallType;
    }
}
