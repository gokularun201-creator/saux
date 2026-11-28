package com.wangzan101.mika.settings;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: McpServerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class McpServerStore$fieldSecrets$1 extends FunctionReferenceImpl implements Function0<Map<String, ? extends String>> {
    McpServerStore$fieldSecrets$1(Object obj) {
        super(0, obj, McpServerStore.class, "loadSecrets", "loadSecrets()Ljava/util/Map;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Map<String, ? extends String> invoke() {
        return ((McpServerStore) this.receiver).loadSecrets();
    }
}
