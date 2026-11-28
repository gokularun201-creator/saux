package com.wangzan101.mika.cap.phone.a11y;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import org.apache.commons.lang3.BooleanUtils;

/* JADX INFO: compiled from: ClickFallback.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u0012JG\u0010\u0016\u001a\u0004\u0018\u0001H\u0017\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u001e0\u001d¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ClickFallback;", "", "<init>", "()V", "MAX_AREA_SHARE", "", "MAX_HEIGHT_SHARE", "MAX_BUTTON_LABEL_LEN", "", "CONFIRM_WORDS", "", "", "OUTWARD_ID_WORDS", "STATEFUL_CJK", "STATEFUL_EN", "ID_SPLIT", "Lkotlin/text/Regex;", "mayBeOutward", "", "label", "resourceId", "clickable", "pickTarget", ExifInterface.GPS_DIRECTION_TRUE, "x", "y", "screenWidth", "screenHeight", "candidates", "", "Lcom/wangzan101/mika/cap/phone/a11y/ClickFallback$Candidate;", "(IIIILjava/lang/Iterable;)Ljava/lang/Object;", "Candidate", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClickFallback {
    public static final double MAX_AREA_SHARE = 0.35d;
    private static final int MAX_BUTTON_LABEL_LEN = 24;
    public static final double MAX_HEIGHT_SHARE = 0.5d;
    public static final ClickFallback INSTANCE = new ClickFallback();
    private static final Set<String> CONFIRM_WORDS = SetsKt.setOf((Object[]) new String[]{"确认", "确定", "完成", "好", "好的", "允许", "同意", "ok", "okay", PageDialog.CONFIRM, "done", BooleanUtils.YES, "allow", "agree"});
    private static final Set<String> OUTWARD_ID_WORDS = SetsKt.setOf((Object[]) new String[]{"send", "submit", "pay", AgentLoop.PAYMENT, "checkout", "order", "delete", "remove", PageDialog.CONFIRM, "post", "publish", TaskService.KEY_REPLY});
    private static final Set<String> STATEFUL_CJK = SetsKt.setOf((Object[]) new String[]{"关注", "订阅", "收藏", "点赞", "喜欢", "静音", "接听", "拨打", "挂断"});
    private static final Set<String> STATEFUL_EN = SetsKt.setOf((Object[]) new String[]{"follow", "following", "unfollow", "like", "liked", "favorite", "favourite", "subscribe", "subscribed", "mute", "muted"});
    private static final Regex ID_SPLIT = new Regex("(?=[A-Z])|[/_\\-.:]+");
    public static final int $stable = 8;

    private ClickFallback() {
    }

    /* JADX INFO: compiled from: ClickFallback.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0019\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B[\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005J\u000e\u0010.\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00105\u001a\u00020\rHÆ\u0003J\t\u00106\u001a\u00020\rHÆ\u0003Jr\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0002\u00108J\u0013\u00109\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010;\u001a\u00020\u0005HÖ\u0001J\t\u0010<\u001a\u00020\nHÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u001f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b \u0010\u0015R\u0011\u0010!\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0015R\u0011\u0010#\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b(\u0010\u0015R\u0011\u0010)\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b*\u0010\u0015¨\u0006="}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ClickFallback$Candidate;", ExifInterface.GPS_DIRECTION_TRUE, "", "item", "left", "", "top", "right", "bottom", "label", "", "resourceId", "scrollable", "", "webView", "<init>", "(Ljava/lang/Object;IIIILjava/lang/String;Ljava/lang/String;ZZ)V", "getItem", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getLeft", "()I", "getTop", "getRight", "getBottom", "getLabel", "()Ljava/lang/String;", "getResourceId", "getScrollable", "()Z", "getWebView", "width", "getWidth", "height", "getHeight", "area", "", "getArea", "()J", "centerX", "getCenterX", "centerY", "getCenterY", "contains", "x", "y", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Object;IIIILjava/lang/String;Ljava/lang/String;ZZ)Lcom/wangzan101/mika/cap/phone/a11y/ClickFallback$Candidate;", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Candidate<T> {
        public static final int $stable = 0;
        private final int bottom;
        private final T item;
        private final String label;
        private final int left;
        private final String resourceId;
        private final int right;
        private final boolean scrollable;
        private final int top;
        private final boolean webView;

        public final T component1() {
            return this.item;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getTop() {
            return this.top;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getRight() {
            return this.right;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getBottom() {
            return this.bottom;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getResourceId() {
            return this.resourceId;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getScrollable() {
            return this.scrollable;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getWebView() {
            return this.webView;
        }

        public final Candidate<T> copy(T item, int left, int top, int right, int bottom, String label, String resourceId, boolean scrollable, boolean webView) {
            return new Candidate<>(item, left, top, right, bottom, label, resourceId, scrollable, webView);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Candidate)) {
                return false;
            }
            Candidate candidate = (Candidate) other;
            return Intrinsics.areEqual(this.item, candidate.item) && this.left == candidate.left && this.top == candidate.top && this.right == candidate.right && this.bottom == candidate.bottom && Intrinsics.areEqual(this.label, candidate.label) && Intrinsics.areEqual(this.resourceId, candidate.resourceId) && this.scrollable == candidate.scrollable && this.webView == candidate.webView;
        }

        public int hashCode() {
            T t = this.item;
            int iHashCode = (((((((((t == null ? 0 : t.hashCode()) * 31) + Integer.hashCode(this.left)) * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.right)) * 31) + Integer.hashCode(this.bottom)) * 31;
            String str = this.label;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.resourceId;
            return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.scrollable)) * 31) + Boolean.hashCode(this.webView);
        }

        public String toString() {
            return "Candidate(item=" + this.item + ", left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ", label=" + this.label + ", resourceId=" + this.resourceId + ", scrollable=" + this.scrollable + ", webView=" + this.webView + ")";
        }

        public Candidate(T t, int i, int i2, int i3, int i4, String str, String str2, boolean z, boolean z2) {
            this.item = t;
            this.left = i;
            this.top = i2;
            this.right = i3;
            this.bottom = i4;
            this.label = str;
            this.resourceId = str2;
            this.scrollable = z;
            this.webView = z2;
        }

        public /* synthetic */ Candidate(Object obj, int i, int i2, int i3, int i4, String str, String str2, boolean z, boolean z2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, i, i2, i3, i4, (i5 & 32) != 0 ? null : str, (i5 & 64) != 0 ? null : str2, (i5 & 128) != 0 ? false : z, (i5 & 256) != 0 ? false : z2);
        }

        public final T getItem() {
            return this.item;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getTop() {
            return this.top;
        }

        public final int getRight() {
            return this.right;
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getResourceId() {
            return this.resourceId;
        }

        public final boolean getScrollable() {
            return this.scrollable;
        }

        public final boolean getWebView() {
            return this.webView;
        }

        public final int getWidth() {
            return RangesKt.coerceAtLeast(this.right - this.left, 0);
        }

        public final int getHeight() {
            return RangesKt.coerceAtLeast(this.bottom - this.top, 0);
        }

        public final long getArea() {
            return ((long) getWidth()) * ((long) getHeight());
        }

        public final int getCenterX() {
            return (this.left + this.right) / 2;
        }

        public final int getCenterY() {
            return (this.top + this.bottom) / 2;
        }

        public final boolean contains(int x, int y) {
            int i = this.left;
            if (x < this.right && i <= x) {
                int i2 = this.top;
                if (y < this.bottom && i2 <= y) {
                    return true;
                }
            }
            return false;
        }
    }

    public static /* synthetic */ boolean mayBeOutward$default(ClickFallback clickFallback, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return clickFallback.mayBeOutward(str, str2, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e1, code lost:
    
        if (com.wangzan101.mika.cap.phone.a11y.ClickFallback.STATEFUL_EN.contains(r11) != false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mayBeOutward(java.lang.String r11, java.lang.String r12, boolean r13) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.a11y.ClickFallback.mayBeOutward(java.lang.String, java.lang.String, boolean):boolean");
    }

    public final <T> T pickTarget(final int x, final int y, int screenWidth, int screenHeight, Iterable<Candidate<T>> candidates) {
        int height;
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        if (screenWidth <= 0 || screenHeight <= 0) {
            return null;
        }
        long j = (long) (((long) screenWidth) * ((long) screenHeight) * 0.35d);
        int i = (int) (((double) screenHeight) * 0.5d);
        ArrayList arrayList = new ArrayList();
        for (Candidate<T> candidate : candidates) {
            Candidate<T> candidate2 = candidate;
            if (!candidate2.getScrollable() && !candidate2.getWebView() && candidate2.getWidth() > 0 && 1 <= (height = candidate2.getHeight()) && height <= i) {
                long area = candidate2.getArea();
                if (1 <= area && area <= j && candidate2.contains(x, y) && !mayBeOutward$default(INSTANCE, candidate2.getLabel(), candidate2.getResourceId(), false, 4, null)) {
                    arrayList.add(candidate);
                }
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.wangzan101.mika.cap.phone.a11y.ClickFallback$pickTarget$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((ClickFallback.Candidate) t).getArea()), Long.valueOf(((ClickFallback.Candidate) t2).getArea()));
            }
        };
        Candidate candidate3 = (Candidate) CollectionsKt.minWithOrNull(arrayList, new Comparator() { // from class: com.wangzan101.mika.cap.phone.a11y.ClickFallback$pickTarget$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                if (iCompare != 0) {
                    return iCompare;
                }
                ClickFallback.Candidate candidate4 = (ClickFallback.Candidate) t;
                ClickFallback.Candidate candidate5 = (ClickFallback.Candidate) t2;
                return ComparisonsKt.compareValues(Double.valueOf(Math.hypot(candidate4.getCenterX() - x, candidate4.getCenterY() - y)), Double.valueOf(Math.hypot(candidate5.getCenterX() - x, candidate5.getCenterY() - y)));
            }
        });
        if (candidate3 != null) {
            return (T) candidate3.getItem();
        }
        return null;
    }
}
