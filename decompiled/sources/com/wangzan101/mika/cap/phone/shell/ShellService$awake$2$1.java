package com.wangzan101.mika.cap.phone.shell;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ShellService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ShellService$awake$2$1 extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
    ShellService$awake$2$1(Object obj) {
        super(1, obj, ShellDisplayOpsKt.class, "pokeDisplay", "pokeDisplay(Lcom/wangzan101/mika/cap/phone/shell/ShellService;I)Z", 1);
    }

    public final Boolean invoke(int i) {
        return Boolean.valueOf(ShellDisplayOpsKt.pokeDisplay((ShellService) this.receiver, i));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }
}
