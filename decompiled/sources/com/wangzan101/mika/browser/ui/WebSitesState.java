package com.wangzan101.mika.browser.ui;

import com.wangzan101.mika.cap.web.SiteEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebSitesSection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/browser/ui/WebSitesState;", "", "sites", "", "Lcom/wangzan101/mika/cap/web/SiteEntry;", "onOpenLogin", "Lkotlin/Function1;", "", "", "onLogout", "", "onLogoutAll", "Lkotlin/Function0;", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getSites", "()Ljava/util/List;", "getOnOpenLogin", "()Lkotlin/jvm/functions/Function1;", "getOnLogout", "getOnLogoutAll", "()Lkotlin/jvm/functions/Function0;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebSitesState {
    public static final int $stable = 8;
    private final Function1<String, Integer> onLogout;
    private final Function0<Unit> onLogoutAll;
    private final Function1<String, Unit> onOpenLogin;
    private final List<SiteEntry> sites;

    /* JADX WARN: Multi-variable type inference failed */
    public WebSitesState(List<SiteEntry> sites, Function1<? super String, Unit> function1, Function1<? super String, Integer> onLogout, Function0<Unit> onLogoutAll) {
        Intrinsics.checkNotNullParameter(sites, "sites");
        Intrinsics.checkNotNullParameter(onLogout, "onLogout");
        Intrinsics.checkNotNullParameter(onLogoutAll, "onLogoutAll");
        this.sites = sites;
        this.onOpenLogin = function1;
        this.onLogout = onLogout;
        this.onLogoutAll = onLogoutAll;
    }

    public final List<SiteEntry> getSites() {
        return this.sites;
    }

    public final Function1<String, Unit> getOnOpenLogin() {
        return this.onOpenLogin;
    }

    public final Function1<String, Integer> getOnLogout() {
        return this.onLogout;
    }

    public final Function0<Unit> getOnLogoutAll() {
        return this.onLogoutAll;
    }
}
