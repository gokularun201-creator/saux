package com.wangzan101.mika.core.cap.web;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.workspace.WorkspacePathCheck;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: WebCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u001a\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"&\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"EVIDENCE_PAGE_CHARS", "", "HOST_RE", "Lkotlin/text/Regex;", "web", "Lcom/wangzan101/mika/core/cap/web/WebPort;", "Lcom/wangzan101/mika/core/tool/ToolContext;", "getWeb", "(Lcom/wangzan101/mika/core/tool/ToolContext;)Lcom/wangzan101/mika/core/cap/web/WebPort;", "dwell", "Lcom/wangzan101/mika/core/cap/web/PageDwell;", "getDwell", "(Lcom/wangzan101/mika/core/tool/ToolContext;)Lcom/wangzan101/mika/core/cap/web/PageDwell;", "workspacePath", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/core/workspace/WorkspacePathCheck;", "getWorkspacePath", "(Lcom/wangzan101/mika/core/tool/ToolContext;)Lkotlin/jvm/functions/Function1;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebCapabilityKt {
    private static final int EVIDENCE_PAGE_CHARS = 3000;
    private static final Regex HOST_RE = new Regex("^[a-z0-9-]+(\\.[a-z0-9-]+)+$");

    public static final WebPort getWeb(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        WebCapability webCapability = (WebCapability) toolContext.get(WebCapability.INSTANCE.getKEY());
        if (webCapability != null) {
            return webCapability.getPort();
        }
        return null;
    }

    public static final PageDwell getDwell(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        WebCapability webCapability = (WebCapability) toolContext.get(WebCapability.INSTANCE.getKEY());
        if (webCapability != null) {
            return webCapability.getDwell();
        }
        return null;
    }

    public static final Function1<String, WorkspacePathCheck> getWorkspacePath(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        WebCapability webCapability = (WebCapability) toolContext.get(WebCapability.INSTANCE.getKEY());
        if (webCapability != null) {
            return webCapability.getWorkspacePath();
        }
        return null;
    }
}
