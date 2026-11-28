package com.wangzan101.mika.core.self;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelfConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"SETTINGS_LIST", "", "SETTINGS_SET", "port", "Lcom/wangzan101/mika/core/self/SelfConfig;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SelfConfigKt {
    public static final String SETTINGS_LIST = "settings_list";
    public static final String SETTINGS_SET = "settings_set";

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelfConfig port(ToolContext toolContext) {
        SelfConfig selfConfig = toolContext.getConfig().getSelfConfig();
        if (selfConfig != null) {
            return selfConfig;
        }
        throw new IllegalStateException("settings tools are only offered when the user allows it".toString());
    }
}
