package com.wangzan101.mika.voicecall;

import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCallAudioRoute.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"chooseRoute", "Lcom/wangzan101/mika/voicecall/RouteDevice;", "available", "", "sdkInt", "", "speakerRequested", "", "(Ljava/util/List;ILjava/lang/Boolean;)Lcom/wangzan101/mika/voicecall/RouteDevice;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallAudioRouteKt {
    public static final RouteDevice chooseRoute(List<? extends RouteDevice> available, int i, Boolean bool) {
        Intrinsics.checkNotNullParameter(available, "available");
        Set set = CollectionsKt.toSet(available);
        if (Intrinsics.areEqual((Object) bool, (Object) true) && set.contains(RouteDevice.Speaker)) {
            return RouteDevice.Speaker;
        }
        if (set.contains(RouteDevice.Wired)) {
            return RouteDevice.Wired;
        }
        if (set.contains(RouteDevice.Bluetooth)) {
            return RouteDevice.Bluetooth;
        }
        if (Intrinsics.areEqual((Object) bool, (Object) false) && set.contains(RouteDevice.Earpiece)) {
            return RouteDevice.Earpiece;
        }
        if (set.contains(RouteDevice.Speaker)) {
            return RouteDevice.Speaker;
        }
        return set.contains(RouteDevice.Earpiece) ? RouteDevice.Earpiece : RouteDevice.Speaker;
    }
}
