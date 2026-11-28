package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StatusCopy.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0017\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tHÆ\u0003JM\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/settings/ui/Explanation;", "", TerminalActivity.EXTRA_TITLE, "", "body", "action", "fix", "Lcom/wangzan101/mika/settings/ui/Fix;", "secondaryAction", "Lkotlin/Pair;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/settings/ui/Fix;Lkotlin/Pair;)V", "getTitle", "()Ljava/lang/String;", "getBody", "getAction", "getFix", "()Lcom/wangzan101/mika/settings/ui/Fix;", "getSecondaryAction", "()Lkotlin/Pair;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Explanation {
    public static final int $stable = 0;
    private final String action;
    private final String body;
    private final Fix fix;
    private final Pair<String, Fix> secondaryAction;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Explanation copy$default(Explanation explanation, String str, String str2, String str3, Fix fix, Pair pair, int i, Object obj) {
        if ((i & 1) != 0) {
            str = explanation.title;
        }
        if ((i & 2) != 0) {
            str2 = explanation.body;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = explanation.action;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            fix = explanation.fix;
        }
        Fix fix2 = fix;
        if ((i & 16) != 0) {
            pair = explanation.secondaryAction;
        }
        return explanation.copy(str, str4, str5, fix2, pair);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Fix getFix() {
        return this.fix;
    }

    public final Pair<String, Fix> component5() {
        return this.secondaryAction;
    }

    public final Explanation copy(String title, String body, String action, Fix fix, Pair<String, ? extends Fix> secondaryAction) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        return new Explanation(title, body, action, fix, secondaryAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Explanation)) {
            return false;
        }
        Explanation explanation = (Explanation) other;
        return Intrinsics.areEqual(this.title, explanation.title) && Intrinsics.areEqual(this.body, explanation.body) && Intrinsics.areEqual(this.action, explanation.action) && this.fix == explanation.fix && Intrinsics.areEqual(this.secondaryAction, explanation.secondaryAction);
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.body.hashCode()) * 31;
        String str = this.action;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Fix fix = this.fix;
        int iHashCode3 = (iHashCode2 + (fix == null ? 0 : fix.hashCode())) * 31;
        Pair<String, Fix> pair = this.secondaryAction;
        return iHashCode3 + (pair != null ? pair.hashCode() : 0);
    }

    public String toString() {
        return "Explanation(title=" + this.title + ", body=" + this.body + ", action=" + this.action + ", fix=" + this.fix + ", secondaryAction=" + this.secondaryAction + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Explanation(String title, String body, String str, Fix fix, Pair<String, ? extends Fix> pair) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        this.title = title;
        this.body = body;
        this.action = str;
        this.fix = fix;
        this.secondaryAction = pair;
    }

    public /* synthetic */ Explanation(String str, String str2, String str3, Fix fix, Pair pair, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, fix, (i & 16) != 0 ? null : pair);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getAction() {
        return this.action;
    }

    public final Fix getFix() {
        return this.fix;
    }

    public final Pair<String, Fix> getSecondaryAction() {
        return this.secondaryAction;
    }
}
