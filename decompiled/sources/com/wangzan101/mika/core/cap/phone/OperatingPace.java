package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.PlacePace;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.wangzan101.mika.core.cap.phone.OperatingPace, still in use, count: 1, list:
  (r0v1 com.wangzan101.mika.core.cap.phone.OperatingPace) from 0x0034: SPUT (r0v1 com.wangzan101.mika.core.cap.phone.OperatingPace) (LINE:52) com.wangzan101.mika.core.cap.phone.OperatingPace.DEFAULT com.wangzan101.mika.core.cap.phone.OperatingPace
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
/* JADX INFO: compiled from: OperatingPace.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\t\u001a\u00020\nJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\t\u001a\u00020\nJ\u0010\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\nR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/OperatingPace;", "", "<init>", "(Ljava/lang/String;I)V", "FAST", "STANDARD", "HUMAN", "appPacing", "Lcom/wangzan101/mika/core/cap/phone/AppPacing;", "random", "Lkotlin/random/Random;", "tempo", "Lcom/wangzan101/mika/core/cap/phone/AppTempo;", "getTempo", "()Lcom/wangzan101/mika/core/cap/phone/AppTempo;", "typing", "Lcom/wangzan101/mika/core/cap/phone/TypingPacing;", "pace", "Lcom/wangzan101/mika/core/screen/uistate/PlacePace;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OperatingPace {
    FAST,
    STANDARD,
    HUMAN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final OperatingPace DEFAULT = new OperatingPace();

    /* JADX INFO: compiled from: OperatingPace.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OperatingPace.values().length];
            try {
                iArr[OperatingPace.FAST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperatingPace.STANDARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperatingPace.HUMAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AppTempo.values().length];
            try {
                iArr2[AppTempo.FAST.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AppTempo.CAREFUL.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AppTempo.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static EnumEntries<OperatingPace> getEntries() {
        return $ENTRIES;
    }

    private OperatingPace() {
        super(str, i);
    }

    static {
    }

    public static /* synthetic */ AppPacing appPacing$default(OperatingPace operatingPace, Random random, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appPacing");
        }
        if ((i & 1) != 0) {
            random = Random.INSTANCE;
        }
        return operatingPace.appPacing(random);
    }

    public final AppPacing appPacing(Random random) {
        Intrinsics.checkNotNullParameter(random, "random");
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return AppPacing.INSTANCE.getOff();
        }
        if (i == 2) {
            return AppPacing.Companion.human$default(AppPacing.INSTANCE, random, null, null, 6, null);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return AppPacing.Companion.human$default(AppPacing.INSTANCE, random, AppPacing.Limits.INSTANCE.getCAREFUL(), null, 4, null);
    }

    public final AppTempo getTempo() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return AppTempo.FAST;
        }
        if (i == 2) {
            return AppTempo.NORMAL;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return AppTempo.CAREFUL;
    }

    public static /* synthetic */ TypingPacing typing$default(OperatingPace operatingPace, PlacePace placePace, Random random, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: typing");
        }
        if ((i & 2) != 0) {
            random = Random.INSTANCE;
        }
        return operatingPace.typing(placePace, random);
    }

    public final TypingPacing typing(PlacePace pace, Random random) {
        Intrinsics.checkNotNullParameter(pace, "pace");
        Intrinsics.checkNotNullParameter(random, "random");
        if (this == FAST) {
            return TypingPacing.INSTANCE.getInstant();
        }
        if (this == HUMAN || pace == PlacePace.CAREFUL) {
            return TypingPacing.INSTANCE.human(random, TypingPacing.Limits.INSTANCE.getCAREFUL());
        }
        return TypingPacing.Companion.human$default(TypingPacing.INSTANCE, random, null, 2, null);
    }

    public static /* synthetic */ TypingPacing typing$default(OperatingPace operatingPace, AppTempo appTempo, Random random, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: typing");
        }
        if ((i & 2) != 0) {
            random = Random.INSTANCE;
        }
        return operatingPace.typing(appTempo, random);
    }

    public final TypingPacing typing(AppTempo tempo, Random random) {
        Intrinsics.checkNotNullParameter(tempo, "tempo");
        Intrinsics.checkNotNullParameter(random, "random");
        int i = WhenMappings.$EnumSwitchMapping$1[tempo.ordinal()];
        if (i == 1) {
            return TypingPacing.INSTANCE.getInstant();
        }
        if (i == 2) {
            return TypingPacing.INSTANCE.human(random, TypingPacing.Limits.INSTANCE.getCAREFUL());
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return TypingPacing.Companion.human$default(TypingPacing.INSTANCE, random, null, 2, null);
    }

    public static /* synthetic */ TypingPacing typing$default(OperatingPace operatingPace, Random random, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: typing");
        }
        if ((i & 1) != 0) {
            random = Random.INSTANCE;
        }
        return operatingPace.typing(random);
    }

    public final TypingPacing typing(Random random) {
        Intrinsics.checkNotNullParameter(random, "random");
        return typing(getTempo(), random);
    }

    /* JADX INFO: compiled from: OperatingPace.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/OperatingPace$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/wangzan101/mika/core/cap/phone/OperatingPace;", "getDEFAULT", "()Lcom/wangzan101/mika/core/cap/phone/OperatingPace;", "parse", "value", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OperatingPace getDEFAULT() {
            return OperatingPace.DEFAULT;
        }

        public final OperatingPace parse(String value) {
            OperatingPace operatingPace;
            OperatingPace next;
            Iterator<OperatingPace> it = OperatingPace.getEntries().iterator();
            do {
                operatingPace = null;
                if (it.hasNext()) {
                    next = it.next();
                }
                return operatingPace;
            } while (!StringsKt.equals(next.name(), value != null ? StringsKt.trim((CharSequence) value).toString() : null, true));
            operatingPace = next;
            return operatingPace;
        }
    }

    public static OperatingPace valueOf(String str) {
        return (OperatingPace) Enum.valueOf(OperatingPace.class, str);
    }

    public static OperatingPace[] values() {
        return (OperatingPace[]) $VALUES.clone();
    }
}
