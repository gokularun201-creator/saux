package com.wangzan101.mika.ui;

import com.google.android.gms.actions.SearchIntents;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MarkdownText.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/ui/FindHighlight;", "", SearchIntents.EXTRA_QUERY, "", "soft", "Landroidx/compose/ui/graphics/Color;", "strong", "focus", "", "focusIndex", "", "<init>", "(Ljava/lang/String;JJLjava/lang/CharSequence;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getQuery", "()Ljava/lang/String;", "getSoft-0d7_KjU", "()J", "J", "getStrong-0d7_KjU", "getFocus", "()Ljava/lang/CharSequence;", "getFocusIndex", "()I", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FindHighlight {
    public static final int $stable = 8;
    private final CharSequence focus;
    private final int focusIndex;
    private final String query;
    private final long soft;
    private final long strong;

    public /* synthetic */ FindHighlight(String str, long j, long j2, CharSequence charSequence, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, j2, charSequence, i);
    }

    private FindHighlight(String query, long j, long j2, CharSequence charSequence, int i) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.query = query;
        this.soft = j;
        this.strong = j2;
        this.focus = charSequence;
        this.focusIndex = i;
    }

    public /* synthetic */ FindHighlight(String str, long j, long j2, CharSequence charSequence, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, j2, (i2 & 8) != 0 ? null : charSequence, (i2 & 16) != 0 ? 0 : i, null);
    }

    public final String getQuery() {
        return this.query;
    }

    /* JADX INFO: renamed from: getSoft-0d7_KjU, reason: not valid java name and from getter */
    public final long getSoft() {
        return this.soft;
    }

    /* JADX INFO: renamed from: getStrong-0d7_KjU, reason: not valid java name and from getter */
    public final long getStrong() {
        return this.strong;
    }

    public final CharSequence getFocus() {
        return this.focus;
    }

    public final int getFocusIndex() {
        return this.focusIndex;
    }
}
