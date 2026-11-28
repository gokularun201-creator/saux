package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.MemberKey;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/agent/StickyTable;", "", "limit", "", "<init>", "(I)V", "map", "com/wangzan101/mika/core/agent/StickyTable$map$1", "Lcom/wangzan101/mika/core/agent/StickyTable$map$1;", "get", "Lcom/wangzan101/mika/core/model/MemberKey;", "key", "", "put", "", "value", "remove", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StickyTable {
    private final int limit;
    private final StickyTable$map$1 map;

    public StickyTable() {
        this(0, 1, null);
    }

    public StickyTable(int i) {
        this.limit = i;
        this.map = new StickyTable$map$1(this);
    }

    public /* synthetic */ StickyTable(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 512 : i);
    }

    public final synchronized MemberKey get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (MemberKey) this.map.get((Object) key);
    }

    public final synchronized void put(String key, MemberKey value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.map.put(key, value);
    }

    public final synchronized void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.map.remove((Object) key);
    }
}
