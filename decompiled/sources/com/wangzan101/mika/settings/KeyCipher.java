package com.wangzan101.mika.settings;

import com.wangzan101.mika.mcp.ui.McpCategory;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeyCipher.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/settings/KeyCipher;", "", "encrypt", "", "plain", "decrypt", McpCategory.DATA, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface KeyCipher {
    byte[] decrypt(byte[] data);

    byte[] encrypt(byte[] plain);
}
