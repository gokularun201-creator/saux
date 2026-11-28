package com.wangzan101.mika.teach.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TeachScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/teach/ui/TeachSummaryView;", "", "display", "", "description", "body", "folded", "", "basic", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getDisplay", "()Ljava/lang/String;", "getDescription", "getBody", "getFolded", "()Ljava/util/List;", "getBasic", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TeachSummaryView {
    public static final int $stable = 8;
    private final boolean basic;
    private final String body;
    private final String description;
    private final String display;
    private final List<String> folded;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TeachSummaryView copy$default(TeachSummaryView teachSummaryView, String str, String str2, String str3, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = teachSummaryView.display;
        }
        if ((i & 2) != 0) {
            str2 = teachSummaryView.description;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = teachSummaryView.body;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            list = teachSummaryView.folded;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            z = teachSummaryView.basic;
        }
        return teachSummaryView.copy(str, str4, str5, list2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final List<String> component4() {
        return this.folded;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getBasic() {
        return this.basic;
    }

    public final TeachSummaryView copy(String display, String description, String body, List<String> folded, boolean basic) {
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(folded, "folded");
        return new TeachSummaryView(display, description, body, folded, basic);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TeachSummaryView)) {
            return false;
        }
        TeachSummaryView teachSummaryView = (TeachSummaryView) other;
        return Intrinsics.areEqual(this.display, teachSummaryView.display) && Intrinsics.areEqual(this.description, teachSummaryView.description) && Intrinsics.areEqual(this.body, teachSummaryView.body) && Intrinsics.areEqual(this.folded, teachSummaryView.folded) && this.basic == teachSummaryView.basic;
    }

    public int hashCode() {
        return (((((((this.display.hashCode() * 31) + this.description.hashCode()) * 31) + this.body.hashCode()) * 31) + this.folded.hashCode()) * 31) + Boolean.hashCode(this.basic);
    }

    public String toString() {
        return "TeachSummaryView(display=" + this.display + ", description=" + this.description + ", body=" + this.body + ", folded=" + this.folded + ", basic=" + this.basic + ")";
    }

    public TeachSummaryView(String display, String description, String body, List<String> folded, boolean z) {
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(folded, "folded");
        this.display = display;
        this.description = description;
        this.body = body;
        this.folded = folded;
        this.basic = z;
    }

    public final String getDisplay() {
        return this.display;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getBody() {
        return this.body;
    }

    public final List<String> getFolded() {
        return this.folded;
    }

    public final boolean getBasic() {
        return this.basic;
    }
}
