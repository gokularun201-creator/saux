package com.wangzan101.mika.capsule;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 com.wangzan101.mika.capsule.CapsuleMode, still in use, count: 1, list:
  (r0v2 com.wangzan101.mika.capsule.CapsuleMode) from 0x0034: SPUT (r0v2 com.wangzan101.mika.capsule.CapsuleMode) (LINE:22) com.wangzan101.mika.capsule.CapsuleMode.DEFAULT com.wangzan101.mika.capsule.CapsuleMode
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleMode;", "", "<init>", "(Ljava/lang/String;I)V", "Off", "DuringTasks", "Always", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleMode {
    Off,
    DuringTasks,
    Always;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CapsuleMode DEFAULT = new CapsuleMode();

    public static EnumEntries<CapsuleMode> getEntries() {
        return $ENTRIES;
    }

    private CapsuleMode() {
        super(str, i);
    }

    static {
    }

    /* JADX INFO: compiled from: CapsuleModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleMode$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "getDEFAULT", "()Lcom/wangzan101/mika/capsule/CapsuleMode;", "parse", "name", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CapsuleMode getDEFAULT() {
            return CapsuleMode.DEFAULT;
        }

        public final CapsuleMode parse(String name) {
            CapsuleMode next;
            Iterator<CapsuleMode> it = CapsuleMode.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.name(), name));
            CapsuleMode capsuleMode = next;
            return capsuleMode == null ? getDEFAULT() : capsuleMode;
        }
    }

    public static CapsuleMode valueOf(String str) {
        return (CapsuleMode) Enum.valueOf(CapsuleMode.class, str);
    }

    public static CapsuleMode[] values() {
        return (CapsuleMode[]) $VALUES.clone();
    }
}
