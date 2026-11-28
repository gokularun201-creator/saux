package com.wangzan101.mika.browser.ui;

import com.wangzan101.mika.browser.SearchEngineSpec;
import com.wangzan101.mika.browser.SearchEngineStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class BrowserScreenKt$BrowserScreen$7$13$1 extends FunctionReferenceImpl implements Function1<SearchEngineSpec, Unit> {
    BrowserScreenKt$BrowserScreen$7$13$1(Object obj) {
        super(1, obj, SearchEngineStore.class, "set", "set(Lcom/wangzan101/mika/browser/SearchEngineSpec;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SearchEngineSpec searchEngineSpec) {
        invoke2(searchEngineSpec);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SearchEngineSpec p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((SearchEngineStore) this.receiver).set(p0);
    }
}
