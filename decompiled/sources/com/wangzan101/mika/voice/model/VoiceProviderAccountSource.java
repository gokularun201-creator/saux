package com.wangzan101.mika.voice.model;

import com.wangzan101.mika.settings.Provider;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: VoiceAccountResolver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\u0002\u001a\u00020\u0003H&¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceProviderAccountSource;", "", "provider", "Lcom/wangzan101/mika/settings/Provider;", "id", "", "activeApiKey", "hasKey", "", "keyRevision", "", "headers", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceProviderAccountSource {
    String activeApiKey(String id);

    boolean hasKey(String id);

    Map<String, String> headers(Provider provider);

    long keyRevision(String id);

    Provider provider(String id);
}
