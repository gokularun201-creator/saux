package com.wangzan101.mika.task;

import android.os.Bundle;
import android.util.Log;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.screen.uistate.AfterTaskMarks;
import com.wangzan101.mika.shell.IMikaShell;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppsAfterTaskEnd.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/task/AppsAfterTaskEnd;", "", "<init>", "()V", "TAG", "", "value", "lastLine", "getLastLine", "()Ljava/lang/String;", RunFacts.LEGACY_FINISH, "Lcom/wangzan101/mika/task/AppsAfterTaskEnd$Outcome;", "shell", "Lcom/wangzan101/mika/shell/IMikaShell;", "displayId", "", "marks", "Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "Outcome", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppsAfterTaskEnd {
    private static final String TAG = "AppsAfterTask";
    private static volatile String lastLine;
    public static final AppsAfterTaskEnd INSTANCE = new AppsAfterTaskEnd();
    public static final int $stable = 8;

    private AppsAfterTaskEnd() {
    }

    public final String getLastLine() {
        return lastLine;
    }

    /* JADX INFO: compiled from: AppsAfterTaskEnd.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/task/AppsAfterTaskEnd$Outcome;", "", AppsAfterTask.KEY_KEPT, "", "", AppsAfterTask.KEY_CLOSED, AppsAfterTask.KEY_NOTE, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getKept", "()Ljava/util/List;", "getClosed", "getNote", "()Ljava/lang/String;", "detail", "getDetail", "diagnostics", "getDiagnostics", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Outcome {
        public static final int $stable = 8;
        private final List<String> closed;
        private final List<String> kept;
        private final String note;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Outcome copy$default(Outcome outcome, List list, List list2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = outcome.kept;
            }
            if ((i & 2) != 0) {
                list2 = outcome.closed;
            }
            if ((i & 4) != 0) {
                str = outcome.note;
            }
            return outcome.copy(list, list2, str);
        }

        public final List<String> component1() {
            return this.kept;
        }

        public final List<String> component2() {
            return this.closed;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        public final Outcome copy(List<String> kept, List<String> closed, String note) {
            Intrinsics.checkNotNullParameter(kept, "kept");
            Intrinsics.checkNotNullParameter(closed, "closed");
            return new Outcome(kept, closed, note);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Outcome)) {
                return false;
            }
            Outcome outcome = (Outcome) other;
            return Intrinsics.areEqual(this.kept, outcome.kept) && Intrinsics.areEqual(this.closed, outcome.closed) && Intrinsics.areEqual(this.note, outcome.note);
        }

        public int hashCode() {
            int iHashCode = ((this.kept.hashCode() * 31) + this.closed.hashCode()) * 31;
            String str = this.note;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Outcome(kept=" + this.kept + ", closed=" + this.closed + ", note=" + this.note + ")";
        }

        public Outcome(List<String> kept, List<String> closed, String str) {
            Intrinsics.checkNotNullParameter(kept, "kept");
            Intrinsics.checkNotNullParameter(closed, "closed");
            this.kept = kept;
            this.closed = closed;
            this.note = str;
        }

        public final List<String> getClosed() {
            return this.closed;
        }

        public final List<String> getKept() {
            return this.kept;
        }

        public final String getNote() {
            return this.note;
        }

        public final String getDetail() {
            String[] strArr = new String[3];
            String strJoinToString$default = CollectionsKt.joinToString$default(this.kept, ",", null, null, 0, null, null, 62, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = "-";
            }
            strArr[0] = "kept " + ((Object) strJoinToString$default);
            String strJoinToString$default2 = CollectionsKt.joinToString$default(this.closed, ",", null, null, 0, null, null, 62, null);
            strArr[1] = "closed " + ((Object) (strJoinToString$default2.length() != 0 ? strJoinToString$default2 : "-"));
            strArr[2] = this.note;
            return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), "; ", null, null, 0, null, null, 62, null);
        }

        public final String getDiagnostics() {
            return AppsAfterTask.INSTANCE.diagnosticsLine(this.kept.size(), this.closed, this.note);
        }
    }

    public final Outcome finish(IMikaShell shell, int displayId, AfterTaskMarks marks) {
        Bundle bundleFinishDisplay;
        Outcome outcome;
        Intrinsics.checkNotNullParameter(shell, "shell");
        List<String> listKeepKeys = marks != null ? marks.keepKeys() : null;
        if (listKeepKeys == null) {
            listKeepKeys = CollectionsKt.emptyList();
        }
        String[] strArr = (String[]) listKeepKeys.toArray(new String[0]);
        List<String> listCloseKeys = marks != null ? marks.closeKeys() : null;
        if (listCloseKeys == null) {
            listCloseKeys = CollectionsKt.emptyList();
        }
        try {
            bundleFinishDisplay = shell.finishDisplay(displayId, strArr, (String[]) listCloseKeys.toArray(new String[0]));
        } catch (Throwable th) {
            Log.w(TAG, "finishDisplay failed; apps close with the display", th);
            bundleFinishDisplay = null;
        }
        if (bundleFinishDisplay == null) {
            outcome = new Outcome(CollectionsKt.emptyList(), CollectionsKt.emptyList(), "closed with the display (helper did not sort them)");
        } else {
            String[] stringArray = bundleFinishDisplay.getStringArray(AppsAfterTask.KEY_KEPT);
            List list = stringArray != null ? ArraysKt.toList(stringArray) : null;
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            String[] stringArray2 = bundleFinishDisplay.getStringArray(AppsAfterTask.KEY_CLOSED);
            List list2 = stringArray2 != null ? ArraysKt.toList(stringArray2) : null;
            if (list2 == null) {
                list2 = CollectionsKt.emptyList();
            }
            outcome = new Outcome(list, list2, bundleFinishDisplay.getString(AppsAfterTask.KEY_NOTE));
        }
        lastLine = outcome.getDiagnostics();
        return outcome;
    }
}
