package com.wangzan101.mika.capsule;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.wangzan101.mika.capsule.CapsuleIdleOpacity, still in use, count: 1, list:
  (r0v1 com.wangzan101.mika.capsule.CapsuleIdleOpacity) from 0x0046: SPUT (r0v1 com.wangzan101.mika.capsule.CapsuleIdleOpacity) (LINE:34) com.wangzan101.mika.capsule.CapsuleIdleOpacity.DEFAULT com.wangzan101.mika.capsule.CapsuleIdleOpacity
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: CapsuleModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity;", "", "percent", "", "<init>", "(Ljava/lang/String;II)V", "getPercent", "()I", "P20", "P40", "P70", "P100", "alpha", "", "getAlpha", "()F", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleIdleOpacity {
    P20(20),
    P40(40),
    P70(70),
    P100(100);

    private final int percent;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CapsuleIdleOpacity DEFAULT = new CapsuleIdleOpacity(40);

    public static EnumEntries<CapsuleIdleOpacity> getEntries() {
        return $ENTRIES;
    }

    private CapsuleIdleOpacity(int i) {
        super(str, i);
        this.percent = i;
    }

    public final int getPercent() {
        return this.percent;
    }

    static {
    }

    public final float getAlpha() {
        return this.percent / 100.0f;
    }

    /* JADX INFO: compiled from: CapsuleModel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity;", "getDEFAULT", "()Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity;", "snap", "percent", "", "parse", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CapsuleIdleOpacity getDEFAULT() {
            return CapsuleIdleOpacity.DEFAULT;
        }

        public final CapsuleIdleOpacity snap(int percent) {
            Iterator<CapsuleIdleOpacity> it = CapsuleIdleOpacity.getEntries().iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            CapsuleIdleOpacity next = it.next();
            if (it.hasNext()) {
                int iAbs = Math.abs(next.getPercent() - percent);
                do {
                    CapsuleIdleOpacity next2 = it.next();
                    int iAbs2 = Math.abs(next2.getPercent() - percent);
                    if (iAbs > iAbs2) {
                        next = next2;
                        iAbs = iAbs2;
                    }
                } while (it.hasNext());
            }
            return next;
        }

        public final CapsuleIdleOpacity parse(int percent) {
            CapsuleIdleOpacity next;
            Iterator<CapsuleIdleOpacity> it = CapsuleIdleOpacity.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.getPercent() != percent);
            CapsuleIdleOpacity capsuleIdleOpacity = next;
            return capsuleIdleOpacity == null ? getDEFAULT() : capsuleIdleOpacity;
        }
    }

    public static CapsuleIdleOpacity valueOf(String str) {
        return (CapsuleIdleOpacity) Enum.valueOf(CapsuleIdleOpacity.class, str);
    }

    public static CapsuleIdleOpacity[] values() {
        return (CapsuleIdleOpacity[]) $VALUES.clone();
    }
}
