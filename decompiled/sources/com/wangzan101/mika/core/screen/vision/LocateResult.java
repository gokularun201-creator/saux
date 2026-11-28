package com.wangzan101.mika.core.screen.vision;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Locator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/screen/vision/LocateResult;", "", "Found", "NotFound", "Lcom/wangzan101/mika/core/screen/vision/LocateResult$Found;", "Lcom/wangzan101/mika/core/screen/vision/LocateResult$NotFound;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LocateResult {

    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003Ji\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010(\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\u0006HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/screen/vision/LocateResult$Found;", "Lcom/wangzan101/mika/core/screen/vision/LocateResult;", "ref", "", "snapshotId", "x", "", "y", "box", "", "seen", TaskService.EXTRA_SOURCE, AppsAfterTask.KEY_NOTE, "unverified", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;II[ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getRef", "()Ljava/lang/String;", "getSnapshotId", "getX", "()I", "getY", "getBox", "()[I", "getSeen", "getSource", "getNote", "getUnverified", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Found implements LocateResult {
        private final int[] box;
        private final String note;
        private final String ref;
        private final String seen;
        private final String snapshotId;
        private final String source;
        private final boolean unverified;
        private final int x;
        private final int y;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRef() {
            return this.ref;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSnapshotId() {
            return this.snapshotId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getY() {
            return this.y;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int[] getBox() {
            return this.box;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSeen() {
            return this.seen;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getUnverified() {
            return this.unverified;
        }

        public final Found copy(String ref, String snapshotId, int x, int y, int[] box, String seen, String source, String note, boolean unverified) {
            Intrinsics.checkNotNullParameter(ref, "ref");
            Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
            Intrinsics.checkNotNullParameter(source, "source");
            return new Found(ref, snapshotId, x, y, box, seen, source, note, unverified);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Found)) {
                return false;
            }
            Found found = (Found) other;
            return Intrinsics.areEqual(this.ref, found.ref) && Intrinsics.areEqual(this.snapshotId, found.snapshotId) && this.x == found.x && this.y == found.y && Intrinsics.areEqual(this.box, found.box) && Intrinsics.areEqual(this.seen, found.seen) && Intrinsics.areEqual(this.source, found.source) && Intrinsics.areEqual(this.note, found.note) && this.unverified == found.unverified;
        }

        public int hashCode() {
            int iHashCode = ((((((this.ref.hashCode() * 31) + this.snapshotId.hashCode()) * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y)) * 31;
            int[] iArr = this.box;
            int iHashCode2 = (iHashCode + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
            String str = this.seen;
            int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.source.hashCode()) * 31;
            String str2 = this.note;
            return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.unverified);
        }

        public String toString() {
            return "Found(ref=" + this.ref + ", snapshotId=" + this.snapshotId + ", x=" + this.x + ", y=" + this.y + ", box=" + Arrays.toString(this.box) + ", seen=" + this.seen + ", source=" + this.source + ", note=" + this.note + ", unverified=" + this.unverified + ")";
        }

        public Found(String ref, String snapshotId, int i, int i2, int[] iArr, String str, String source, String str2, boolean z) {
            Intrinsics.checkNotNullParameter(ref, "ref");
            Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
            Intrinsics.checkNotNullParameter(source, "source");
            this.ref = ref;
            this.snapshotId = snapshotId;
            this.x = i;
            this.y = i2;
            this.box = iArr;
            this.seen = str;
            this.source = source;
            this.note = str2;
            this.unverified = z;
        }

        public /* synthetic */ Found(String str, String str2, int i, int i2, int[] iArr, String str3, String str4, String str5, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, i, i2, iArr, str3, str4, str5, (i3 & 256) != 0 ? false : z);
        }

        public final String getRef() {
            return this.ref;
        }

        public final String getSnapshotId() {
            return this.snapshotId;
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }

        public final int[] getBox() {
            return this.box;
        }

        public final String getSeen() {
            return this.seen;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getNote() {
            return this.note;
        }

        public final boolean getUnverified() {
            return this.unverified;
        }
    }

    /* JADX INFO: compiled from: Locator.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/screen/vision/LocateResult$NotFound;", "Lcom/wangzan101/mika/core/screen/vision/LocateResult;", HelperHandoff.KEY_REASON, "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getMessage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NotFound implements LocateResult {
        private final String message;
        private final String reason;

        public static /* synthetic */ NotFound copy$default(NotFound notFound, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = notFound.reason;
            }
            if ((i & 2) != 0) {
                str2 = notFound.message;
            }
            return notFound.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final NotFound copy(String reason, String message) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(message, "message");
            return new NotFound(reason, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotFound)) {
                return false;
            }
            NotFound notFound = (NotFound) other;
            return Intrinsics.areEqual(this.reason, notFound.reason) && Intrinsics.areEqual(this.message, notFound.message);
        }

        public int hashCode() {
            return (this.reason.hashCode() * 31) + this.message.hashCode();
        }

        public String toString() {
            return "NotFound(reason=" + this.reason + ", message=" + this.message + ")";
        }

        public NotFound(String reason, String message) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(message, "message");
            this.reason = reason;
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getReason() {
            return this.reason;
        }
    }
}
