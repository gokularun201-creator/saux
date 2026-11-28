package com.wangzan101.mika.proactive;

import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: StoreCodec.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/proactive/NewerStoreVersion;", "Ljava/io/IOException;", "found", "", "known", "<init>", "(II)V", "getFound", "()I", "getKnown", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewerStoreVersion extends IOException {
    public static final int $stable = 8;
    private final int found;
    private final int known;

    public NewerStoreVersion(int i, int i2) {
        super("store written by a newer version: " + i + " > " + i2);
        this.found = i;
        this.known = i2;
    }

    public final int getFound() {
        return this.found;
    }

    public final int getKnown() {
        return this.known;
    }
}
