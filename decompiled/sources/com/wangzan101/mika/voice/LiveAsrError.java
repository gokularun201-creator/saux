package com.wangzan101.mika.voice;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LiveAsr.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/LiveAsrError;", "Ljava/io/IOException;", "code", "", "auth", "", "<init>", "(Ljava/lang/String;Z)V", "getCode", "()Ljava/lang/String;", "getAuth", "()Z", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LiveAsrError extends IOException {
    public static final int $stable = 8;
    private final boolean auth;
    private final String code;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAsrError(String code, boolean z) {
        super("ASR error " + code);
        Intrinsics.checkNotNullParameter(code, "code");
        this.code = code;
        this.auth = z;
    }

    public /* synthetic */ LiveAsrError(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }

    public final boolean getAuth() {
        return this.auth;
    }

    public final String getCode() {
        return this.code;
    }
}
