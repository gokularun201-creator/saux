package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DwellStop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0016B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/PageLimitReached;", "Lcom/wangzan101/mika/core/screen/uistate/DwellStop;", KnowledgeIndex.SITE, "", "pages", "", "cap", "scope", "Lcom/wangzan101/mika/core/screen/uistate/PageLimitReached$Scope;", "<init>", "(Ljava/lang/String;IILcom/wangzan101/mika/core/screen/uistate/PageLimitReached$Scope;)V", "getSite", "()Ljava/lang/String;", "getPages", "()I", "getCap", "getScope", "()Lcom/wangzan101/mika/core/screen/uistate/PageLimitReached$Scope;", "code", "getCode", "detail", "getDetail", "Scope", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageLimitReached extends DwellStop {
    private final int cap;
    private final int pages;
    private final Scope scope;
    private final String site;

    public final int getCap() {
        return this.cap;
    }

    public final int getPages() {
        return this.pages;
    }

    public final Scope getScope() {
        return this.scope;
    }

    public final String getSite() {
        return this.site;
    }

    /* JADX INFO: compiled from: DwellStop.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/PageLimitReached$Scope;", "", "wireName", "", "label", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getWireName", "()Ljava/lang/String;", "getLabel", "APP_SCREENS", "WEB_PAGES", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Scope {
        APP_SCREENS("app_screens", "app screen"),
        WEB_PAGES("web_pages", "web page");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String label;
        private final String wireName;

        public static EnumEntries<Scope> getEntries() {
            return $ENTRIES;
        }

        Scope(String str, String str2) {
            this.wireName = str;
            this.label = str2;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getWireName() {
            return this.wireName;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageLimitReached(String site, int i, int i2, Scope scope) {
        super("Mika reached its per-task " + scope.getLabel() + " budget for " + site + " (" + i + "/" + i2 + ").", null);
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.site = site;
        this.pages = i;
        this.cap = i2;
        this.scope = scope;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.DwellStop
    public String getCode() {
        return DwellStopKt.PAGE_LIMIT;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.DwellStop
    public String getDetail() {
        return getMessage();
    }
}
