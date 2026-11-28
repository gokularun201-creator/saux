package com.wangzan101.mika.chat.ui;

import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShareIntents.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0003\u0004\u0005\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ParsedShare;", "U", "", "Text", "Files", "Rejected", "Lcom/wangzan101/mika/chat/ui/ParsedShare$Files;", "Lcom/wangzan101/mika/chat/ui/ParsedShare$Rejected;", "Lcom/wangzan101/mika/chat/ui/ParsedShare$Text;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ParsedShare<U> {

    /* JADX INFO: compiled from: ShareIntents.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ParsedShare$Text;", "Lcom/wangzan101/mika/chat/ui/ParsedShare;", "", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Text implements ParsedShare {
        public static final int $stable = 0;
        private final String text;

        public static /* synthetic */ Text copy$default(Text text, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = text.text;
            }
            return text.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Text copy(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Text(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Text) && Intrinsics.areEqual(this.text, ((Text) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "Text(text=" + this.text + ")";
        }

        public Text(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: ShareIntents.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JO\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u000bHÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ParsedShare$Files;", "U", "Lcom/wangzan101/mika/chat/ui/ParsedShare;", "text", "", "uris", "", "type", "clipUris", "", "overLimit", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;I)V", "getText", "()Ljava/lang/String;", "getUris", "()Ljava/util/List;", "getType", "getClipUris", "()Ljava/util/Set;", "getOverLimit", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Files<U> implements ParsedShare<U> {
        public static final int $stable = 8;
        private final Set<U> clipUris;
        private final int overLimit;
        private final String text;
        private final String type;
        private final List<U> uris;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Files copy$default(Files files, String str, List list, String str2, Set set, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = files.text;
            }
            if ((i2 & 2) != 0) {
                list = files.uris;
            }
            List list2 = list;
            if ((i2 & 4) != 0) {
                str2 = files.type;
            }
            String str3 = str2;
            if ((i2 & 8) != 0) {
                set = files.clipUris;
            }
            Set set2 = set;
            if ((i2 & 16) != 0) {
                i = files.overLimit;
            }
            return files.copy(str, list2, str3, set2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final List<U> component2() {
            return this.uris;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getType() {
            return this.type;
        }

        public final Set<U> component4() {
            return this.clipUris;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getOverLimit() {
            return this.overLimit;
        }

        public final Files<U> copy(String text, List<? extends U> uris, String type, Set<? extends U> clipUris, int overLimit) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(uris, "uris");
            Intrinsics.checkNotNullParameter(clipUris, "clipUris");
            return new Files<>(text, uris, type, clipUris, overLimit);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Files)) {
                return false;
            }
            Files files = (Files) other;
            return Intrinsics.areEqual(this.text, files.text) && Intrinsics.areEqual(this.uris, files.uris) && Intrinsics.areEqual(this.type, files.type) && Intrinsics.areEqual(this.clipUris, files.clipUris) && this.overLimit == files.overLimit;
        }

        public int hashCode() {
            int iHashCode = ((this.text.hashCode() * 31) + this.uris.hashCode()) * 31;
            String str = this.type;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.clipUris.hashCode()) * 31) + Integer.hashCode(this.overLimit);
        }

        public String toString() {
            return "Files(text=" + this.text + ", uris=" + this.uris + ", type=" + this.type + ", clipUris=" + this.clipUris + ", overLimit=" + this.overLimit + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Files(String text, List<? extends U> uris, String str, Set<? extends U> clipUris, int i) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(uris, "uris");
            Intrinsics.checkNotNullParameter(clipUris, "clipUris");
            this.text = text;
            this.uris = uris;
            this.type = str;
            this.clipUris = clipUris;
            this.overLimit = i;
        }

        public /* synthetic */ Files(String str, List list, String str2, Set set, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, str2, set, (i2 & 16) != 0 ? 0 : i);
        }

        public final String getText() {
            return this.text;
        }

        public final List<U> getUris() {
            return this.uris;
        }

        public final String getType() {
            return this.type;
        }

        public final Set<U> getClipUris() {
            return this.clipUris;
        }

        public final int getOverLimit() {
            return this.overLimit;
        }
    }

    /* JADX INFO: compiled from: ShareIntents.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ParsedShare$Rejected;", "Lcom/wangzan101/mika/chat/ui/ParsedShare;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rejected implements ParsedShare {
        public static final int $stable = 0;
        public static final Rejected INSTANCE = new Rejected();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rejected)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -371619093;
        }

        public String toString() {
            return "Rejected";
        }

        private Rejected() {
        }
    }
}
