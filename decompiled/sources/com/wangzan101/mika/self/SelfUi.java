package com.wangzan101.mika.self;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.self.SelfScreen;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SelfUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0014J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000eR\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/self/SelfUi;", "", "<init>", "()V", "_request", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/self/SelfUiRequest;", "request", "Lkotlinx/coroutines/flow/StateFlow;", "getRequest", "()Lkotlinx/coroutines/flow/StateFlow;", "serial", "Ljava/util/concurrent/atomic/AtomicLong;", "requestOpen", "", "screen", "Lcom/wangzan101/mika/core/self/SelfScreen;", "file", "Lcom/wangzan101/mika/self/SelfFileRequest;", ImagesContract.URL, "", "loginHost", "newTab", "", "show", AppsAfterTask.KEY_NOTE, "consumed", "", "id", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelfUi {
    public static final int $stable = 8;
    private final MutableStateFlow<SelfUiRequest> _request;
    private final StateFlow<SelfUiRequest> request;
    private final AtomicLong serial;

    public SelfUi() {
        MutableStateFlow<SelfUiRequest> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._request = MutableStateFlow;
        this.request = FlowKt.asStateFlow(MutableStateFlow);
        this.serial = new AtomicLong();
    }

    public final StateFlow<SelfUiRequest> getRequest() {
        return this.request;
    }

    public static /* synthetic */ long requestOpen$default(SelfUi selfUi, SelfScreen selfScreen, SelfFileRequest selfFileRequest, String str, String str2, boolean z, boolean z2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            selfScreen = null;
        }
        if ((i & 2) != 0) {
            selfFileRequest = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            z2 = true;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        return selfUi.requestOpen(selfScreen, selfFileRequest, str, str2, z, z2, str3);
    }

    public final long requestOpen(SelfScreen screen, SelfFileRequest file, String url, String loginHost, boolean newTab, boolean show, String note) {
        long jIncrementAndGet = this.serial.incrementAndGet();
        this._request.setValue(new SelfUiRequest(jIncrementAndGet, screen, file, url, loginHost, newTab, show, note, 0L, 256, null));
        return jIncrementAndGet;
    }

    public final void consumed(long id) {
        SelfUiRequest value = this._request.getValue();
        if (value == null || value.getId() != id) {
            return;
        }
        this._request.setValue(null);
    }
}
