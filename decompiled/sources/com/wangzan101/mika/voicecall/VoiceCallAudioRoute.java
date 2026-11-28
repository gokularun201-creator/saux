package com.wangzan101.mika.voicecall;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: VoiceCallAudioRoute.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004*\u0001\u0017\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0012J\u0006\u0010\u001f\u001a\u00020\u001aJ\b\u0010 \u001a\u00020\u001aH\u0002J\u001e\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$H\u0002J\u0016\u0010%\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$H\u0002J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0$H\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018¨\u0006("}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallAudioRoute;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "manager", "Landroid/media/AudioManager;", "kotlin.jvm.PlatformType", "_route", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/voicecall/RouteDevice;", "route", "Lkotlinx/coroutines/flow/StateFlow;", "getRoute", "()Lkotlinx/coroutines/flow/StateFlow;", "lock", "active", "", "speakerRequested", "Ljava/lang/Boolean;", "legacySpeakerBefore", "hotPlug", "com/wangzan101/mika/voicecall/VoiceCallAudioRoute$hotPlug$1", "Lcom/wangzan101/mika/voicecall/VoiceCallAudioRoute$hotPlug$1;", "begin", "", "speaker", "(Ljava/lang/Boolean;)V", "setSpeakerRequested", "requested", "end", "refresh", "applyLocked", "desired", "available", "", "readSystemRoute", "availableDevices", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallAudioRoute {
    private final MutableStateFlow<RouteDevice> _route;
    private boolean active;
    private final VoiceCallAudioRoute$hotPlug$1 hotPlug;
    private boolean legacySpeakerBefore;
    private final Object lock;
    private final AudioManager manager;
    private final StateFlow<RouteDevice> route;
    private Boolean speakerRequested;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Type inference failed for: r2v8, types: [com.wangzan101.mika.voicecall.VoiceCallAudioRoute$hotPlug$1] */
    public VoiceCallAudioRoute(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.manager = (AudioManager) context.getApplicationContext().getSystemService(AudioManager.class);
        MutableStateFlow<RouteDevice> MutableStateFlow = StateFlowKt.MutableStateFlow(RouteDevice.Speaker);
        this._route = MutableStateFlow;
        this.route = MutableStateFlow;
        this.lock = new Object();
        this.hotPlug = new AudioDeviceCallback() { // from class: com.wangzan101.mika.voicecall.VoiceCallAudioRoute$hotPlug$1
            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesAdded(AudioDeviceInfo[] addedDevices) {
                Intrinsics.checkNotNullParameter(addedDevices, "addedDevices");
                this.this$0.refresh();
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesRemoved(AudioDeviceInfo[] removedDevices) {
                Intrinsics.checkNotNullParameter(removedDevices, "removedDevices");
                this.this$0.refresh();
            }
        };
    }

    public final StateFlow<RouteDevice> getRoute() {
        return this.route;
    }

    public static /* synthetic */ void begin$default(VoiceCallAudioRoute voiceCallAudioRoute, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = null;
        }
        voiceCallAudioRoute.begin(bool);
    }

    public final void begin(Boolean speaker) {
        synchronized (this.lock) {
            if (!this.active) {
                this.active = true;
                this.legacySpeakerBefore = this.manager.isSpeakerphoneOn();
                this.manager.registerAudioDeviceCallback(this.hotPlug, null);
            }
            this.speakerRequested = speaker;
            Unit unit = Unit.INSTANCE;
        }
        refresh();
    }

    public final void setSpeakerRequested(boolean requested) {
        synchronized (this.lock) {
            this.speakerRequested = Boolean.valueOf(requested);
            Unit unit = Unit.INSTANCE;
        }
        refresh();
    }

    public final void end() {
        synchronized (this.lock) {
            if (this.active) {
                this.active = false;
                this.manager.unregisterAudioDeviceCallback(this.hotPlug);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    VoiceCallAudioRoute voiceCallAudioRoute = this;
                    if (Build.VERSION.SDK_INT >= 31) {
                        this.manager.clearCommunicationDevice();
                    } else {
                        this.manager.setSpeakerphoneOn(this.legacySpeakerBefore);
                    }
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refresh() {
        synchronized (this.lock) {
            if (this.active) {
                List<RouteDevice> listAvailableDevices = availableDevices();
                Pair pair = TuplesKt.to(listAvailableDevices, VoiceCallAudioRouteKt.chooseRoute(listAvailableDevices, Build.VERSION.SDK_INT, this.speakerRequested));
                applyLocked((RouteDevice) pair.getSecond(), (List) pair.getFirst());
            }
        }
    }

    private final void applyLocked(RouteDevice desired, List<? extends RouteDevice> available) {
        AudioDeviceInfo audioDeviceInfo;
        int i = 0;
        if (Build.VERSION.SDK_INT >= 31) {
            if (Companion.routeOf(this.manager.getCommunicationDevice()) != desired) {
                AudioDeviceInfo[] devices = this.manager.getDevices(2);
                Intrinsics.checkNotNullExpressionValue(devices, "getDevices(...)");
                AudioDeviceInfo[] audioDeviceInfoArr = devices;
                int length = audioDeviceInfoArr.length;
                while (true) {
                    if (i >= length) {
                        audioDeviceInfo = null;
                        break;
                    }
                    audioDeviceInfo = audioDeviceInfoArr[i];
                    if (Companion.routeOf(audioDeviceInfo) == desired) {
                        break;
                    } else {
                        i++;
                    }
                }
                AudioDeviceInfo audioDeviceInfo2 = audioDeviceInfo;
                if (audioDeviceInfo2 != null) {
                    this.manager.setCommunicationDevice(audioDeviceInfo2);
                }
            }
        } else {
            boolean z = desired == RouteDevice.Speaker;
            if (this.manager.isSpeakerphoneOn() != z) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    VoiceCallAudioRoute voiceCallAudioRoute = this;
                    this.manager.setSpeakerphoneOn(z);
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        this._route.setValue(readSystemRoute(available));
    }

    private final RouteDevice readSystemRoute(List<? extends RouteDevice> available) {
        if (Build.VERSION.SDK_INT >= 31) {
            RouteDevice routeDeviceRouteOf = Companion.routeOf(this.manager.getCommunicationDevice());
            if (routeDeviceRouteOf != null) {
                return routeDeviceRouteOf;
            }
            return available.contains(RouteDevice.Earpiece) ? RouteDevice.Earpiece : RouteDevice.Speaker;
        }
        if (this.manager.isSpeakerphoneOn()) {
            return RouteDevice.Speaker;
        }
        if (this.manager.isWiredHeadsetOn()) {
            return RouteDevice.Wired;
        }
        if (this.manager.isBluetoothScoOn()) {
            return RouteDevice.Bluetooth;
        }
        return available.contains(RouteDevice.Earpiece) ? RouteDevice.Earpiece : RouteDevice.Speaker;
    }

    private final List<RouteDevice> availableDevices() {
        AudioDeviceInfo[] devices = this.manager.getDevices(2);
        Intrinsics.checkNotNullExpressionValue(devices, "getDevices(...)");
        ArrayList arrayList = new ArrayList();
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            RouteDevice routeDeviceRouteOf = Companion.routeOf(audioDeviceInfo);
            if (routeDeviceRouteOf != null) {
                arrayList.add(routeDeviceRouteOf);
            }
        }
        return CollectionsKt.distinct(arrayList);
    }

    /* JADX INFO: compiled from: VoiceCallAudioRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallAudioRoute$Companion;", "", "<init>", "()V", "routeOf", "Lcom/wangzan101/mika/voicecall/RouteDevice;", "device", "Landroid/media/AudioDeviceInfo;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RouteDevice routeOf(AudioDeviceInfo device) {
            Integer numValueOf = device != null ? Integer.valueOf(device.getType()) : null;
            if (numValueOf != null && numValueOf.intValue() == 2) {
                return RouteDevice.Speaker;
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                return RouteDevice.Earpiece;
            }
            if ((numValueOf != null && numValueOf.intValue() == 3) || ((numValueOf != null && numValueOf.intValue() == 4) || (numValueOf != null && numValueOf.intValue() == 22))) {
                return RouteDevice.Wired;
            }
            if ((numValueOf != null && numValueOf.intValue() == 7) || ((numValueOf != null && numValueOf.intValue() == 26) || (numValueOf != null && numValueOf.intValue() == 23))) {
                return RouteDevice.Bluetooth;
            }
            if ((numValueOf != null && numValueOf.intValue() == 11) || (numValueOf != null && numValueOf.intValue() == 12)) {
                return RouteDevice.Wired;
            }
            return null;
        }
    }
}
