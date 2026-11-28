package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalPortScan.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eRN\u0010\u0004\u001aB\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b \u0007* \u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/OwnListeningPorts;", "", "<init>", "()V", "ports", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "", "kotlin.jvm.PlatformType", "", "add", "", "port", "remove", "snapshot", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OwnListeningPorts {
    public static final OwnListeningPorts INSTANCE = new OwnListeningPorts();
    private static final ConcurrentHashMap.KeySetView<Integer, Boolean> ports = ConcurrentHashMap.newKeySet();

    private OwnListeningPorts() {
    }

    public final void add(int port) {
        ConcurrentHashMap.KeySetView<Integer, Boolean> ports2 = ports;
        Intrinsics.checkNotNullExpressionValue(ports2, "ports");
        ports2.add(Integer.valueOf(port));
    }

    public final void remove(int port) {
        ConcurrentHashMap.KeySetView<Integer, Boolean> ports2 = ports;
        Intrinsics.checkNotNullExpressionValue(ports2, "ports");
        ports2.remove(Integer.valueOf(port));
    }

    public final Set<Integer> snapshot() {
        ConcurrentHashMap.KeySetView<Integer, Boolean> ports2 = ports;
        Intrinsics.checkNotNullExpressionValue(ports2, "ports");
        return CollectionsKt.toSet(ports2);
    }
}
