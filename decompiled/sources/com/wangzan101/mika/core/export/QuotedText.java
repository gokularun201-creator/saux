package com.wangzan101.mika.core.export;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportContracts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/export/QuotedText;", "", MainScreenWatch.KEY_FROM, "Lcom/wangzan101/mika/core/export/QuoteSource;", "text", "", "<init>", "(Lcom/wangzan101/mika/core/export/QuoteSource;Ljava/lang/String;)V", "getFrom", "()Lcom/wangzan101/mika/core/export/QuoteSource;", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QuotedText {
    private final QuoteSource from;
    private final String text;

    public static /* synthetic */ QuotedText copy$default(QuotedText quotedText, QuoteSource quoteSource, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            quoteSource = quotedText.from;
        }
        if ((i & 2) != 0) {
            str = quotedText.text;
        }
        return quotedText.copy(quoteSource, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuoteSource getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final QuotedText copy(QuoteSource from, String text) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(text, "text");
        return new QuotedText(from, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotedText)) {
            return false;
        }
        QuotedText quotedText = (QuotedText) other;
        return this.from == quotedText.from && Intrinsics.areEqual(this.text, quotedText.text);
    }

    public int hashCode() {
        return (this.from.hashCode() * 31) + this.text.hashCode();
    }

    public String toString() {
        return "QuotedText(from=" + this.from + ", text=" + this.text + ")";
    }

    public QuotedText(QuoteSource from, String text) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(text, "text");
        this.from = from;
        this.text = text;
    }

    public final QuoteSource getFrom() {
        return this.from;
    }

    public final String getText() {
        return this.text;
    }
}
