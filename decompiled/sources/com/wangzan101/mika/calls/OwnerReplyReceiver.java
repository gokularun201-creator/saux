package com.wangzan101.mika.calls;

import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.wangzan101.mika.MikaApp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OwnerReplyReceiver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/calls/OwnerReplyReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OwnerReplyReceiver extends BroadcastReceiver {
    public static final int $stable = 8;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent.getAction(), OwnerAskNotifier.ACTION_REPLY)) {
            Context applicationContext = context.getApplicationContext();
            String string = null;
            MikaApp mikaApp = applicationContext instanceof MikaApp ? (MikaApp) applicationContext : null;
            if (mikaApp == null) {
                return;
            }
            Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
            if (resultsFromIntent != null && (charSequence = resultsFromIntent.getCharSequence(OwnerAskNotifier.KEY_REPLY)) != null) {
                string = charSequence.toString();
            }
            OwnerAskNotifier.INSTANCE.deliver(mikaApp, mikaApp.getOwnerQuestions(), intent.getStringExtra(OwnerAskNotifier.EXTRA_TOKEN), string, intent.getStringExtra(OwnerAskNotifier.EXTRA_CONVERSATION));
        }
    }
}
