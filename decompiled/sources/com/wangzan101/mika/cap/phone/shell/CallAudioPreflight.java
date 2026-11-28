package com.wangzan101.mika.cap.phone.shell;

import android.os.Bundle;
import android.os.Looper;
import android.os.Process;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: CallAudioPreflight.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/CallAudioPreflight;", "", "<init>", "()V", "main", "", "args", "", "", "([Ljava/lang/String;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallAudioPreflight {
    public static final int $stable = 0;
    public static final CallAudioPreflight INSTANCE = new CallAudioPreflight();

    private CallAudioPreflight() {
    }

    @JvmStatic
    public static final void main(String[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (Process.myUid() != 2000) {
            System.err.println("Run as Android shell UID 2000.");
            System.exit(2);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
        Looper.prepareMainLooper();
        final Bundle bundleProbe = new ShellCallAudio(ShellContext.INSTANCE.create()).probe(0);
        System.out.println((Object) CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{HelperHandoff.KEY_UID, "sdk", "direct", "redirect", "telephonyRx", "telephonyTx", "ready", "verified", HelperHandoff.KEY_REASON}), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.CallAudioPreflight$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallAudioPreflight.main$lambda$0(bundleProbe, (String) obj);
            }
        }, 30, null));
        System.out.flush();
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence main$lambda$0(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return key + "=" + bundle.get(key);
    }
}
