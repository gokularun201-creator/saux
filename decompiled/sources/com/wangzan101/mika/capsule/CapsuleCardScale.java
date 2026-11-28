package com.wangzan101.mika.capsule;

import androidx.compose.ui.unit.Dp;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.wangzan101.mika.capsule.CapsuleCardScale, still in use, count: 1, list:
  (r0v1 com.wangzan101.mika.capsule.CapsuleCardScale) from 0x0046: SPUT (r0v1 com.wangzan101.mika.capsule.CapsuleCardScale) (LINE:54) com.wangzan101.mika.capsule.CapsuleCardScale.DEFAULT com.wangzan101.mika.capsule.CapsuleCardScale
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleCardScale;", "", "percent", "", "<init>", "(Ljava/lang/String;II)V", "getPercent", "()I", "Small", "Normal", "Large", "XLarge", "factor", "", "getFactor", "()F", "width", "Landroidx/compose/ui/unit/Dp;", "screenWidthDp", "width-u2uoSUM", "(I)F", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleCardScale {
    Small(85),
    Normal(100),
    Large(115),
    XLarge(130);

    private final int percent;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CapsuleCardScale DEFAULT = new CapsuleCardScale(100);

    public static EnumEntries<CapsuleCardScale> getEntries() {
        return $ENTRIES;
    }

    private CapsuleCardScale(int i) {
        super(str, i);
        this.percent = i;
    }

    public final int getPercent() {
        return this.percent;
    }

    static {
    }

    public final float getFactor() {
        return this.percent / 100.0f;
    }

    /* JADX INFO: renamed from: width-u2uoSUM, reason: not valid java name */
    public final float m7138widthu2uoSUM(int screenWidthDp) {
        return ((Dp) ComparisonsKt.minOf(Dp.m6300boximpl(CapsuleModelKt.getCardWidth()), Dp.m6300boximpl(Dp.m6302constructorimpl(RangesKt.coerceAtLeast((screenWidthDp - 24) / getFactor(), 240.0f / getFactor()))))).m6316unboximpl();
    }

    /* JADX INFO: compiled from: CapsuleModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleCardScale$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/wangzan101/mika/capsule/CapsuleCardScale;", "getDEFAULT", "()Lcom/wangzan101/mika/capsule/CapsuleCardScale;", "parse", "percent", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CapsuleCardScale getDEFAULT() {
            return CapsuleCardScale.DEFAULT;
        }

        public final CapsuleCardScale parse(int percent) {
            CapsuleCardScale next;
            Iterator<CapsuleCardScale> it = CapsuleCardScale.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.getPercent() != percent);
            CapsuleCardScale capsuleCardScale = next;
            return capsuleCardScale == null ? getDEFAULT() : capsuleCardScale;
        }
    }

    public static CapsuleCardScale valueOf(String str) {
        return (CapsuleCardScale) Enum.valueOf(CapsuleCardScale.class, str);
    }

    public static CapsuleCardScale[] values() {
        return (CapsuleCardScale[]) $VALUES.clone();
    }
}
