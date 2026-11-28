package com.wangzan101.mika.voice.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: VoiceCredentials.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceCredentialBackend;", "", "read", "", VoiceVendors.F_SECRET_ID, "write", "", "value", "delete", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceCredentialBackend {
    void delete(String secretId);

    String read(String secretId);

    boolean write(String secretId, String value);
}
