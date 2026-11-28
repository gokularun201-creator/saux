package com.wangzan101.mika.core.cap.web;

import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: PageDialogs.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0007J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0015\u001a\u00020\fR\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PageDialogs;", "", "<init>", "()V", "pending", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/screen/uistate/PageDialog;", "Lcom/wangzan101/mika/core/cap/web/DialogReply;", "current", "getCurrent", "()Lcom/wangzan101/mika/core/screen/uistate/PageDialog;", AbstractCircuitBreaker.PROPERTY_NAME, "", "dialog", TaskService.KEY_REPLY, TaskService.EXTRA_ANSWER, "Lcom/wangzan101/mika/core/cap/web/DialogAnswer;", "accept", "", "text", "", AppAfterTask.CLOSE, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageDialogs {
    private Pair<PageDialog, ? extends DialogReply> pending;

    public final synchronized PageDialog getCurrent() {
        Pair<PageDialog, ? extends DialogReply> pair;
        pair = this.pending;
        return pair != null ? pair.getFirst() : null;
    }

    public final void open(PageDialog dialog, DialogReply reply) {
        Pair<PageDialog, ? extends DialogReply> pair;
        DialogReply second;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(reply, "reply");
        synchronized (this) {
            pair = this.pending;
            this.pending = TuplesKt.to(dialog, reply);
        }
        if (pair == null || (second = pair.getSecond()) == null) {
            return;
        }
        second.dismiss();
    }

    public final DialogAnswer answer(boolean accept, String text) {
        Pair<PageDialog, ? extends DialogReply> pair;
        String defaultText;
        synchronized (this) {
            pair = this.pending;
            defaultText = null;
            this.pending = null;
        }
        if (pair == null) {
            return DialogAnswer.NoDialog.INSTANCE;
        }
        PageDialog pageDialogComponent1 = pair.component1();
        DialogReply dialogReplyComponent2 = pair.component2();
        boolean zAreEqual = Intrinsics.areEqual(pageDialogComponent1.getKind(), PageDialog.PROMPT);
        if (accept) {
            if (zAreEqual) {
                if (text == null) {
                    defaultText = pageDialogComponent1.getDefaultText();
                    if (defaultText == null) {
                        defaultText = "";
                    }
                } else {
                    defaultText = text;
                }
            }
            dialogReplyComponent2.accept(defaultText);
        } else {
            dialogReplyComponent2.dismiss();
        }
        return new DialogAnswer.Answered(pageDialogComponent1, accept, (text == null || (zAreEqual && accept)) ? false : true);
    }

    public final void close() {
        Pair<PageDialog, ? extends DialogReply> pair;
        DialogReply second;
        synchronized (this) {
            pair = this.pending;
            this.pending = null;
        }
        if (pair == null || (second = pair.getSecond()) == null) {
            return;
        }
        second.dismiss();
    }
}
