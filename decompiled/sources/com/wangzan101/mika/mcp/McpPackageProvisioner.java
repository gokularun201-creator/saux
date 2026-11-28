package com.wangzan101.mika.mcp;

import com.wangzan101.mika.core.cap.mcp.McpPackageSpec;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: McpPackageManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/mcp/McpPackageProvisioner;", "", "prepare", "", "", VoiceVendors.F_WORKSPACE, "spec", "Lcom/wangzan101/mika/core/cap/mcp/McpPackageSpec;", "confirmed", "", "(Ljava/lang/String;Lcom/wangzan101/mika/core/cap/mcp/McpPackageSpec;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface McpPackageProvisioner {
    Object prepare(String str, McpPackageSpec mcpPackageSpec, boolean z, Continuation<? super List<String>> continuation);
}
