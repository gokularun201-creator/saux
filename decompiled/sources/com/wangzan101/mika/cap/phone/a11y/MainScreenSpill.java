package com.wangzan101.mika.cap.phone.a11y;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainScreenSpill.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\bÁ\u0002\u0018\u00002\u00020\u0001:\u0006/01234B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005Jh\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\b\u0002\u0010\u0019\u001a\u00020\bJ\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\bJ\\\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\u001e\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\bJ$\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u00152\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010+\u001a\u00020\bJ\\\u0010,\u001a\u0004\u0018\u00010\f2\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\u0019\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill;", "", "<init>", "()V", "MAIN", "", "NEW", "isUserTap", "", "eventType", "decide", "", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Verdict;", "arrivals", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Arrival;", "since", "", "windowMs", "topBefore", "excluded", "", "", "userTaps", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Tap;", "homePackages", "userActiveBefore", "handling", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Handling;", "systemPackage", "systemPicker", "optionsMatch", "picked", "chooserTask", "gone", "slackMs", "waitMs", "needsUser", "passwordField", "readable", "secureWindow", "authenticatorUi", "pkg", "authenticators", "hasLauncher", "verdict", "a", "homeReturns", "Arrival", "Tap", "Verdict", "PullBack", "InUse", "Handling", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MainScreenSpill {
    public static final int $stable = 0;
    public static final MainScreenSpill INSTANCE = new MainScreenSpill();
    public static final int MAIN = 0;
    public static final int NEW = -1;

    /* JADX INFO: compiled from: MainScreenSpill.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Handling;", "", "<init>", "(Ljava/lang/String;I)V", "Move", "LeaveForUser", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Handling {
        Move,
        LeaveForUser;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Handling> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MainScreenSpill.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Verdict;", "", "arrival", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Arrival;", "getArrival", "()Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Arrival;", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$InUse;", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$PullBack;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Verdict {
        Arrival getArrival();
    }

    public final boolean isUserTap(int eventType) {
        return eventType == 1 || eventType == 2 || eventType == 1048576;
    }

    public final boolean needsUser(boolean passwordField, boolean readable, boolean secureWindow) {
        return passwordField || (!readable && secureWindow);
    }

    private MainScreenSpill() {
    }

    /* JADX INFO: compiled from: MainScreenSpill.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jg\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010(\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Arrival;", "", "taskId", "", "packageName", "", "userId", MainScreenWatch.KEY_AT, "", MainScreenWatch.KEY_FROM, MainScreenWatch.KEY_SAME_TASK, "", "standard", MainScreenWatch.KEY_NOW, "topActivity", "<init>", "(ILjava/lang/String;IJIZZILjava/lang/String;)V", "getTaskId", "()I", "getPackageName", "()Ljava/lang/String;", "getUserId", "getAt", "()J", "getFrom", "getSameTask", "()Z", "getStandard", "getNow", "getTopActivity", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Arrival {
        public static final int $stable = 0;
        private final long at;
        private final int from;
        private final int now;
        private final String packageName;
        private final boolean sameTask;
        private final boolean standard;
        private final int taskId;
        private final String topActivity;
        private final int userId;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getUserId() {
            return this.userId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getFrom() {
            return this.from;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getSameTask() {
            return this.sameTask;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getStandard() {
            return this.standard;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getNow() {
            return this.now;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getTopActivity() {
            return this.topActivity;
        }

        public final Arrival copy(int taskId, String packageName, int userId, long at, int from, boolean sameTask, boolean standard, int now, String topActivity) {
            return new Arrival(taskId, packageName, userId, at, from, sameTask, standard, now, topActivity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Arrival)) {
                return false;
            }
            Arrival arrival = (Arrival) other;
            return this.taskId == arrival.taskId && Intrinsics.areEqual(this.packageName, arrival.packageName) && this.userId == arrival.userId && this.at == arrival.at && this.from == arrival.from && this.sameTask == arrival.sameTask && this.standard == arrival.standard && this.now == arrival.now && Intrinsics.areEqual(this.topActivity, arrival.topActivity);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.taskId) * 31;
            String str = this.packageName;
            int iHashCode2 = (((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.userId)) * 31) + Long.hashCode(this.at)) * 31) + Integer.hashCode(this.from)) * 31) + Boolean.hashCode(this.sameTask)) * 31) + Boolean.hashCode(this.standard)) * 31) + Integer.hashCode(this.now)) * 31;
            String str2 = this.topActivity;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Arrival(taskId=" + this.taskId + ", packageName=" + this.packageName + ", userId=" + this.userId + ", at=" + this.at + ", from=" + this.from + ", sameTask=" + this.sameTask + ", standard=" + this.standard + ", now=" + this.now + ", topActivity=" + this.topActivity + ")";
        }

        public Arrival(int i, String str, int i2, long j, int i3, boolean z, boolean z2, int i4, String str2) {
            this.taskId = i;
            this.packageName = str;
            this.userId = i2;
            this.at = j;
            this.from = i3;
            this.sameTask = z;
            this.standard = z2;
            this.now = i4;
            this.topActivity = str2;
        }

        public /* synthetic */ Arrival(int i, String str, int i2, long j, int i3, boolean z, boolean z2, int i4, String str2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, i2, j, i3, z, z2, i4, (i5 & 256) != 0 ? null : str2);
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int getUserId() {
            return this.userId;
        }

        public final long getAt() {
            return this.at;
        }

        public final int getFrom() {
            return this.from;
        }

        public final boolean getSameTask() {
            return this.sameTask;
        }

        public final boolean getStandard() {
            return this.standard;
        }

        public final int getNow() {
            return this.now;
        }

        public final String getTopActivity() {
            return this.topActivity;
        }
    }

    /* JADX INFO: compiled from: MainScreenSpill.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Tap;", "", MainScreenWatch.KEY_AT, "", "packageName", "", "<init>", "(JLjava/lang/String;)V", "getAt", "()J", "getPackageName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Tap {
        public static final int $stable = 0;
        private final long at;
        private final String packageName;

        public static /* synthetic */ Tap copy$default(Tap tap, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = tap.at;
            }
            if ((i & 2) != 0) {
                str = tap.packageName;
            }
            return tap.copy(j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        public final Tap copy(long at, String packageName) {
            return new Tap(at, packageName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tap)) {
                return false;
            }
            Tap tap = (Tap) other;
            return this.at == tap.at && Intrinsics.areEqual(this.packageName, tap.packageName);
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.at) * 31;
            String str = this.packageName;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Tap(at=" + this.at + ", packageName=" + this.packageName + ")";
        }

        public Tap(long j, String str) {
            this.at = j;
            this.packageName = str;
        }

        public final long getAt() {
            return this.at;
        }

        public final String getPackageName() {
            return this.packageName;
        }
    }

    /* JADX INFO: compiled from: MainScreenSpill.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$PullBack;", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Verdict;", "arrival", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Arrival;", "<init>", "(Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Arrival;)V", "getArrival", "()Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Arrival;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PullBack implements Verdict {
        public static final int $stable = 0;
        private final Arrival arrival;

        public static /* synthetic */ PullBack copy$default(PullBack pullBack, Arrival arrival, int i, Object obj) {
            if ((i & 1) != 0) {
                arrival = pullBack.arrival;
            }
            return pullBack.copy(arrival);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Arrival getArrival() {
            return this.arrival;
        }

        public final PullBack copy(Arrival arrival) {
            Intrinsics.checkNotNullParameter(arrival, "arrival");
            return new PullBack(arrival);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PullBack) && Intrinsics.areEqual(this.arrival, ((PullBack) other).arrival);
        }

        public int hashCode() {
            return this.arrival.hashCode();
        }

        public String toString() {
            return "PullBack(arrival=" + this.arrival + ")";
        }

        public PullBack(Arrival arrival) {
            Intrinsics.checkNotNullParameter(arrival, "arrival");
            this.arrival = arrival;
        }

        @Override // com.wangzan101.mika.cap.phone.a11y.MainScreenSpill.Verdict
        public Arrival getArrival() {
            return this.arrival;
        }
    }

    /* JADX INFO: compiled from: MainScreenSpill.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$InUse;", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Verdict;", "arrival", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Arrival;", "<init>", "(Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Arrival;)V", "getArrival", "()Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Arrival;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class InUse implements Verdict {
        public static final int $stable = 0;
        private final Arrival arrival;

        public static /* synthetic */ InUse copy$default(InUse inUse, Arrival arrival, int i, Object obj) {
            if ((i & 1) != 0) {
                arrival = inUse.arrival;
            }
            return inUse.copy(arrival);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Arrival getArrival() {
            return this.arrival;
        }

        public final InUse copy(Arrival arrival) {
            Intrinsics.checkNotNullParameter(arrival, "arrival");
            return new InUse(arrival);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InUse) && Intrinsics.areEqual(this.arrival, ((InUse) other).arrival);
        }

        public int hashCode() {
            return this.arrival.hashCode();
        }

        public String toString() {
            return "InUse(arrival=" + this.arrival + ")";
        }

        public InUse(Arrival arrival) {
            Intrinsics.checkNotNullParameter(arrival, "arrival");
            this.arrival = arrival;
        }

        @Override // com.wangzan101.mika.cap.phone.a11y.MainScreenSpill.Verdict
        public Arrival getArrival() {
            return this.arrival;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List decide$default(MainScreenSpill mainScreenSpill, List list, long j, long j2, int i, Set set, List list2, Set set2, boolean z, int i2, Object obj) {
        return mainScreenSpill.decide(list, j, j2, i, set, list2, (i2 & 64) != 0 ? SetsKt.emptySet() : set2, (i2 & 128) != 0 ? false : z);
    }

    public final List<Verdict> decide(List<Arrival> arrivals, long since, long windowMs, int topBefore, Set<String> excluded, List<Tap> userTaps, Set<String> homePackages, boolean userActiveBefore) {
        Intrinsics.checkNotNullParameter(arrivals, "arrivals");
        Intrinsics.checkNotNullParameter(excluded, "excluded");
        Intrinsics.checkNotNullParameter(userTaps, "userTaps");
        Intrinsics.checkNotNullParameter(homePackages, "homePackages");
        List<Arrival> listSortedWith = CollectionsKt.sortedWith(arrivals, new Comparator() { // from class: com.wangzan101.mika.cap.phone.a11y.MainScreenSpill$decide$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((MainScreenSpill.Arrival) t).getAt()), Long.valueOf(((MainScreenSpill.Arrival) t2).getAt()));
            }
        });
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSortedWith) {
            if (CollectionsKt.contains(homePackages, ((Arrival) obj).getPackageName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Long.valueOf(((Arrival) it.next()).getAt()));
        }
        ArrayList arrayList4 = arrayList3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Arrival arrival : listSortedWith) {
            Verdict verdict = verdict(arrival, since, windowMs, topBefore, excluded, userTaps, arrayList4, userActiveBefore);
            if (verdict != null) {
                linkedHashMap.remove(Integer.valueOf(arrival.getTaskId()));
                linkedHashMap.put(Integer.valueOf(arrival.getTaskId()), verdict);
            }
        }
        Collection collectionValues = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }

    public final Handling handling(boolean systemPackage, boolean systemPicker, boolean optionsMatch) {
        return (systemPackage && (systemPicker || optionsMatch)) ? Handling.LeaveForUser : Handling.Move;
    }

    public final Arrival picked(List<Arrival> arrivals, int chooserTask, long gone, long slackMs, long waitMs, int topBefore, Set<String> excluded, Set<String> homePackages) {
        Intrinsics.checkNotNullParameter(arrivals, "arrivals");
        Intrinsics.checkNotNullParameter(excluded, "excluded");
        Intrinsics.checkNotNullParameter(homePackages, "homePackages");
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrivals) {
            if (((Arrival) obj).getTaskId() != chooserTask) {
                arrayList.add(obj);
            }
        }
        List listDecide$default = decide$default(this, arrayList, gone - slackMs, waitMs + slackMs, topBefore, excluded, CollectionsKt.emptyList(), homePackages, false, 128, null);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listDecide$default) {
            if (obj2 instanceof PullBack) {
                arrayList2.add(obj2);
            }
        }
        PullBack pullBack = (PullBack) CollectionsKt.lastOrNull((List) arrayList2);
        if (pullBack != null) {
            return pullBack.getArrival();
        }
        return null;
    }

    public final boolean authenticatorUi(String pkg, Set<String> authenticators, boolean hasLauncher) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(authenticators, "authenticators");
        return authenticators.contains(pkg) && !hasLauncher;
    }

    private final Verdict verdict(Arrival a, long since, long windowMs, int topBefore, Set<String> excluded, List<Tap> userTaps, List<Long> homeReturns, boolean userActiveBefore) {
        String packageName;
        if (a.getAt() < since || a.getAt() > windowMs + since || (packageName = a.getPackageName()) == null || !a.getStandard() || excluded.contains(packageName)) {
            return null;
        }
        if ((a.getFrom() != -1 && a.getFrom() != 0) || a.getNow() != 0) {
            return null;
        }
        List<Long> list = homeReturns;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                if (since <= jLongValue && jLongValue <= a.getAt()) {
                    return null;
                }
            }
        }
        List<Tap> list2 = userTaps;
        boolean z = list2 instanceof Collection;
        if (!z || !list2.isEmpty()) {
            for (Tap tap : list2) {
                long at = a.getAt();
                long at2 = tap.getAt();
                if (since <= at2 && at2 <= at) {
                    return null;
                }
            }
        }
        if (userActiveBefore) {
            return new InUse(a);
        }
        if (!z || !list2.isEmpty()) {
            for (Tap tap2 : list2) {
                if (tap2.getAt() >= a.getAt() && Intrinsics.areEqual(tap2.getPackageName(), packageName)) {
                    return new InUse(a);
                }
            }
        }
        if (a.getTaskId() != topBefore) {
            return new PullBack(a);
        }
        if (a.getSameTask()) {
            return new InUse(a);
        }
        return null;
    }
}
