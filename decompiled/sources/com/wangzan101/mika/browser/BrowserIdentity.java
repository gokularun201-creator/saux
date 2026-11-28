package com.wangzan101.mika.browser;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserIdentity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/browser/BrowserIdentity;", "", "<init>", "()V", "mobile", "", "loginForMika", "agentMobile", "userDesktop", "loginFlow", KnowledgeIndex.SITE, "Lcom/wangzan101/mika/browser/FavoriteSite;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserIdentity {
    public static final int $stable = 0;
    public static final BrowserIdentity INSTANCE = new BrowserIdentity();

    public final boolean mobile(boolean loginForMika, boolean agentMobile, boolean userDesktop) {
        if (loginForMika) {
            return agentMobile;
        }
        return !userDesktop;
    }

    private BrowserIdentity() {
    }

    public final boolean loginFlow(FavoriteSite site) {
        Intrinsics.checkNotNullParameter(site, "site");
        return !site.getLoggedIn();
    }
}
