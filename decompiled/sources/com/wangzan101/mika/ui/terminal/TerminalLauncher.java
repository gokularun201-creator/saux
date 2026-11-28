package com.wangzan101.mika.ui.terminal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.voice.model.VoiceVendors;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: TerminalActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tJ \u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/ui/terminal/TerminalLauncher;", "", "<init>", "()V", AbstractCircuitBreaker.PROPERTY_NAME, "", "context", "Landroid/content/Context;", TerminalActivity.EXTRA_CONVERSATION, "", TerminalActivity.EXTRA_TITLE, "openWorkspace", VoiceVendors.F_WORKSPACE, "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalLauncher {
    public static final int $stable = 0;
    public static final TerminalLauncher INSTANCE = new TerminalLauncher();

    private TerminalLauncher() {
    }

    public final void open(Context context, String conversationId, String title) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intent intentPutExtra = new Intent(context, (Class<?>) TerminalActivity.class).putExtra(TerminalActivity.EXTRA_CONVERSATION, conversationId).putExtra(TerminalActivity.EXTRA_TITLE, title);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        if (!(context instanceof Activity)) {
            intentPutExtra.addFlags(268435456);
        }
        context.startActivity(intentPutExtra);
    }

    public final void openWorkspace(Context context, WorkspaceKey workspace, String title) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intent intentPutExtra = new Intent(context, (Class<?>) TerminalActivity.class).putExtra(TerminalActivity.EXTRA_WORKSPACE, workspace.getWire()).putExtra(TerminalActivity.EXTRA_TITLE, title);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        if (!(context instanceof Activity)) {
            intentPutExtra.addFlags(268435456);
        }
        context.startActivity(intentPutExtra);
    }
}
