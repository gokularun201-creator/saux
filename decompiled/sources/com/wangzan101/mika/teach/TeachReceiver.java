package com.wangzan101.mika.teach;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.wangzan101.mika.MikaApp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TeachReceiver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/teach/TeachReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachReceiver extends BroadcastReceiver {
    public static final int $stable = 8;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Context applicationContext = context.getApplicationContext();
        MikaApp mikaApp = applicationContext instanceof MikaApp ? (MikaApp) applicationContext : null;
        if (mikaApp == null || !mikaApp.getTeachReady() || (action = intent.getAction()) == null) {
            return;
        }
        switch (action.hashCode()) {
            case -1680879628:
                if (action.equals(TeachNotifier.PAUSE)) {
                    mikaApp.getTeach().pause();
                }
                break;
            case -1293377959:
                if (action.equals(TeachNotifier.END)) {
                    mikaApp.getTeach().end();
                    break;
                }
                break;
            case -506765873:
                if (action.equals(TeachNotifier.RESUME)) {
                    mikaApp.getTeach().resume();
                    break;
                }
                break;
            case 2043946780:
                if (action.equals(TeachNotifier.DISCARD)) {
                    mikaApp.getTeach().discard();
                    break;
                }
                break;
        }
    }
}
