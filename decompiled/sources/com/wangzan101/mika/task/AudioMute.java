package com.wangzan101.mika.task;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskRecovery.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\"\u0010\r\u001a\u00020\t2\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/task/AudioMute;", "", "port", "Lcom/wangzan101/mika/task/AudioPort;", "store", "Lcom/wangzan101/mika/task/MarkerStore;", "<init>", "(Lcom/wangzan101/mika/task/AudioPort;Lcom/wangzan101/mika/task/MarkerStore;)V", "mute", "", "packageName", "", "restore", "restoreAll", "setMode", "Lkotlin/Function2;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioMute {
    public static final int $stable = 0;
    private final AudioPort port;
    private final MarkerStore store;

    public AudioMute(AudioPort port, MarkerStore store) {
        Intrinsics.checkNotNullParameter(port, "port");
        Intrinsics.checkNotNullParameter(store, "store");
        this.port = port;
        this.store = store;
    }

    public final synchronized boolean mute(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Map<String, String> mapLoad = this.store.load();
        if (mapLoad == null) {
            mapLoad = MapsKt.emptyMap();
        }
        if (!mapLoad.containsKey(packageName)) {
            String strMode = this.port.mode(packageName);
            if (strMode == null) {
                return false;
            }
            this.store.save(MapsKt.plus(mapLoad, TuplesKt.to(packageName, strMode)));
        }
        return this.port.mute(packageName);
    }

    public final synchronized boolean restore(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Map<String, String> mapLoad = this.store.load();
        if (mapLoad == null) {
            mapLoad = MapsKt.emptyMap();
        }
        if (!mapLoad.containsKey(packageName)) {
            return true;
        }
        AudioPort audioPort = this.port;
        String str = mapLoad.get(packageName);
        if (str == null) {
            str = "default";
        }
        if (!audioPort.setMode(packageName, str)) {
            return false;
        }
        Map<String, String> mapMinus = MapsKt.minus(mapLoad, packageName);
        if (mapMinus.isEmpty()) {
            this.store.clear();
        } else {
            this.store.save(mapMinus);
        }
        return true;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.AudioMute$restoreAll$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskRecovery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<String, String, Boolean> {
        AnonymousClass1(Object obj) {
            super(2, obj, AudioPort.class, "setMode", "setMode(Ljava/lang/String;Ljava/lang/String;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Boolean invoke(String p0, String p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            return Boolean.valueOf(((AudioPort) this.receiver).setMode(p0, p1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean restoreAll$default(AudioMute audioMute, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            function2 = new AnonymousClass1(audioMute.port);
        }
        return audioMute.restoreAll(function2);
    }

    public final synchronized boolean restoreAll(Function2<? super String, ? super String, Boolean> setMode) {
        Intrinsics.checkNotNullParameter(setMode, "setMode");
        Map<String, String> mapLoad = this.store.load();
        if (mapLoad == null) {
            return true;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : mapLoad.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value == null) {
                value = "default";
            }
            if (!setMode.invoke(key, value).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            this.store.clear();
        } else {
            this.store.save(linkedHashMap);
        }
        return linkedHashMap.isEmpty();
    }
}
