package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.shell.AppAudioKey;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: AppMuter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00060\b\u00128\u0010\r\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00060\u000e\u0012!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00120\b¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010!\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\"J\u001d\u0010#\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\"J\u001d\u0010$\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\"J\u001d\u0010%\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010&J\u001d\u0010'\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010&J\u001d\u0010(\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010&J\u0010\u0010)\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010\r\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00060\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00120\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0016j\b\u0012\u0004\u0012\u00020\t`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0016j\b\u0012\u0004\u0012\u00020\t`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0016j\b\u0012\u0004\u0012\u00020\t`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001c0\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/task/AppMuter;", "", AudioCapabilityKt.AUDIO, "Lcom/wangzan101/mika/task/AudioMute;", PocketGuardManager.ENABLED, "Lkotlin/Function0;", "", "mutable", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "packageName", "onMainScreen", "Lkotlin/Function2;", "", "user", "failed", "", "<init>", "(Lcom/wangzan101/mika/task/AudioMute;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "muted", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "early", "unmuted", "_userUnmuted", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "userUnmuted", "Lkotlinx/coroutines/flow/StateFlow;", "getUserUnmuted", "()Lkotlinx/coroutines/flow/StateFlow;", "beforeOpen", "(Ljava/lang/String;Ljava/lang/Integer;)V", "opened", "notOpened", "release", "(Ljava/lang/String;Ljava/lang/Integer;)Z", "unmute", "muteAgain", "wanted", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppMuter {
    public static final int $stable = 8;
    private final MutableStateFlow<Set<String>> _userUnmuted;
    private final AudioMute audio;
    private final HashSet<String> early;
    private final Function0<Boolean> enabled;
    private final Function1<String, Unit> failed;
    private final Function1<String, Boolean> mutable;
    private final HashSet<String> muted;
    private final Function2<String, Integer, Boolean> onMainScreen;
    private final HashSet<String> unmuted;
    private final StateFlow<Set<String>> userUnmuted;

    /* JADX WARN: Multi-variable type inference failed */
    public AppMuter(AudioMute audio, Function0<Boolean> enabled, Function1<? super String, Boolean> mutable, Function2<? super String, ? super Integer, Boolean> onMainScreen, Function1<? super String, Unit> failed) {
        Intrinsics.checkNotNullParameter(audio, "audio");
        Intrinsics.checkNotNullParameter(enabled, "enabled");
        Intrinsics.checkNotNullParameter(mutable, "mutable");
        Intrinsics.checkNotNullParameter(onMainScreen, "onMainScreen");
        Intrinsics.checkNotNullParameter(failed, "failed");
        this.audio = audio;
        this.enabled = enabled;
        this.mutable = mutable;
        this.onMainScreen = onMainScreen;
        this.failed = failed;
        this.muted = new HashSet<>();
        this.early = new HashSet<>();
        this.unmuted = new HashSet<>();
        MutableStateFlow<Set<String>> MutableStateFlow = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this._userUnmuted = MutableStateFlow;
        this.userUnmuted = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<Set<String>> getUserUnmuted() {
        return this.userUnmuted;
    }

    public final synchronized void beforeOpen(String packageName, Integer user) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String strOf = AppAudioKey.INSTANCE.of(packageName, user);
        if (!this.muted.contains(strOf) && !this.unmuted.contains(strOf) && wanted(packageName) && !this.onMainScreen.invoke(packageName, user).booleanValue()) {
            if (this.audio.mute(strOf)) {
                this.muted.add(strOf);
                this.early.add(strOf);
            }
        }
    }

    public final synchronized void opened(String packageName, Integer user) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String strOf = AppAudioKey.INSTANCE.of(packageName, user);
        this.early.remove(strOf);
        if (!this.muted.contains(strOf) && !this.unmuted.contains(strOf) && wanted(packageName)) {
            if (!this.onMainScreen.invoke(packageName, user).booleanValue() && this.audio.mute(strOf)) {
                this.muted.add(strOf);
                return;
            }
            this.failed.invoke(packageName);
        }
    }

    public final synchronized void notOpened(String packageName, Integer user) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String strOf = AppAudioKey.INSTANCE.of(packageName, user);
        if (this.early.remove(strOf)) {
            if (this.audio.restore(strOf)) {
                this.muted.remove(strOf);
            }
        }
    }

    public final synchronized boolean release(String packageName, Integer user) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String strOf = AppAudioKey.INSTANCE.of(packageName, user);
        this.early.remove(strOf);
        if (!this.audio.restore(strOf)) {
            return false;
        }
        this.muted.remove(strOf);
        return true;
    }

    public final synchronized boolean unmute(String packageName, Integer user) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String strOf = AppAudioKey.INSTANCE.of(packageName, user);
        if (!this.audio.restore(strOf)) {
            return false;
        }
        this.early.remove(strOf);
        this.muted.remove(strOf);
        this.unmuted.add(strOf);
        this._userUnmuted.setValue(CollectionsKt.toSet(this.unmuted));
        return true;
    }

    public final synchronized boolean muteAgain(String packageName, Integer user) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String strOf = AppAudioKey.INSTANCE.of(packageName, user);
        if (!this.audio.mute(strOf)) {
            return false;
        }
        this.early.remove(strOf);
        this.unmuted.remove(strOf);
        this.muted.add(strOf);
        this._userUnmuted.setValue(CollectionsKt.toSet(this.unmuted));
        return true;
    }

    private final boolean wanted(String packageName) {
        return this.enabled.invoke().booleanValue() && this.mutable.invoke(packageName).booleanValue();
    }
}
