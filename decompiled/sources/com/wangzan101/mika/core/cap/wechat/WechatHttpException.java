package com.wangzan101.mika.core.cap.wechat;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: WechatApi.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatHttpException;", "Ljava/io/IOException;", "httpCode", "", "<init>", "(I)V", "getHttpCode", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatHttpException extends IOException {
    private final int httpCode;

    public WechatHttpException(int i) {
        super("WeChat HTTP " + i);
        this.httpCode = i;
    }

    public final int getHttpCode() {
        return this.httpCode;
    }
}
