package com.wangzan101.mika.settings;

import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpServerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class McpServerStore$fieldSecrets$2 extends FunctionReferenceImpl implements Function1<Map<String, ? extends String>, Unit> {
    McpServerStore$fieldSecrets$2(Object obj) {
        super(1, obj, McpServerStore.class, "saveSecrets", "saveSecrets(Ljava/util/Map;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends String> map) throws IOException {
        invoke2((Map<String, String>) map);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Map<String, String> p0) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((McpServerStore) this.receiver).saveSecrets(p0);
    }
}
