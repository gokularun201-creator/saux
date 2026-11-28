package com.wangzan101.mika.core.agent;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EachRunner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0004\u0019\u001a\u001b\u001cB#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ~\u0010\t\u001a\u00020\n2\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u001c\u0010\u0010\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0018R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/agent/EachRunner;", "", InterfacesKt.DESCRIBED_ROLE, "", "text", "onError", "Lcom/wangzan101/mika/core/agent/EachRunner$OnError;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/agent/EachRunner$OnError;)V", "run", "Lcom/wangzan101/mika/core/agent/EachRunner$Summary;", "read", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "Lkotlinx/serialization/json/JsonObject;", "scroll", "", "doItem", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/agent/EachCursor$Item;", "", "maxItems", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "OnError", "Outcome", "Summary", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EachRunner {
    private static final int MAX_ITEMS = 100000;
    private final OnError onError;
    private final String role;
    private final String text;

    /* JADX INFO: compiled from: EachRunner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/agent/EachRunner$OnError;", "", "<init>", "(Ljava/lang/String;I)V", "Stop", "Skip", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum OnError {
        Stop,
        Skip;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<OnError> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.EachRunner$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: EachRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.EachRunner", f = "EachRunner.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {44, MotionEventCompat.AXIS_GENERIC_16, CapsuleController.PILL_DP}, m = "run", n = {"read", "scroll", "doItem", "cursor", "outcomes", "maxItems", "justScrolled", "read", "scroll", "doItem", "cursor", "outcomes", "s", "maxItems", "read", "scroll", "doItem", "cursor", "outcomes", "maxItems"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EachRunner.this.run(null, null, null, 0, this);
        }
    }

    public EachRunner(String str, String str2, OnError onError) {
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.role = str;
        this.text = str2;
        this.onError = onError;
    }

    /* JADX INFO: compiled from: EachRunner.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/agent/EachRunner$Outcome;", "", "contentKey", "", "ok", "", "<init>", "(Ljava/lang/String;Z)V", "getContentKey", "()Ljava/lang/String;", "getOk", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Outcome {
        private final String contentKey;
        private final boolean ok;

        public static /* synthetic */ Outcome copy$default(Outcome outcome, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = outcome.contentKey;
            }
            if ((i & 2) != 0) {
                z = outcome.ok;
            }
            return outcome.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContentKey() {
            return this.contentKey;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getOk() {
            return this.ok;
        }

        public final Outcome copy(String contentKey, boolean ok) {
            Intrinsics.checkNotNullParameter(contentKey, "contentKey");
            return new Outcome(contentKey, ok);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Outcome)) {
                return false;
            }
            Outcome outcome = (Outcome) other;
            return Intrinsics.areEqual(this.contentKey, outcome.contentKey) && this.ok == outcome.ok;
        }

        public int hashCode() {
            return (this.contentKey.hashCode() * 31) + Boolean.hashCode(this.ok);
        }

        public String toString() {
            return "Outcome(contentKey=" + this.contentKey + ", ok=" + this.ok + ")";
        }

        public Outcome(String contentKey, boolean z) {
            Intrinsics.checkNotNullParameter(contentKey, "contentKey");
            this.contentKey = contentKey;
            this.ok = z;
        }

        public final String getContentKey() {
            return this.contentKey;
        }

        public final boolean getOk() {
            return this.ok;
        }
    }

    /* JADX INFO: compiled from: EachRunner.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/agent/EachRunner$Summary;", "", "done", "", "failed", "stoppedAt", "", "perItem", "", "Lcom/wangzan101/mika/core/agent/EachRunner$Outcome;", "<init>", "(IILjava/lang/String;Ljava/util/List;)V", "getDone", "()I", "getFailed", "getStoppedAt", "()Ljava/lang/String;", "getPerItem", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Summary {
        private final int done;
        private final int failed;
        private final List<Outcome> perItem;
        private final String stoppedAt;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Summary copy$default(Summary summary, int i, int i2, String str, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = summary.done;
            }
            if ((i3 & 2) != 0) {
                i2 = summary.failed;
            }
            if ((i3 & 4) != 0) {
                str = summary.stoppedAt;
            }
            if ((i3 & 8) != 0) {
                list = summary.perItem;
            }
            return summary.copy(i, i2, str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDone() {
            return this.done;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getFailed() {
            return this.failed;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStoppedAt() {
            return this.stoppedAt;
        }

        public final List<Outcome> component4() {
            return this.perItem;
        }

        public final Summary copy(int done, int failed, String stoppedAt, List<Outcome> perItem) {
            Intrinsics.checkNotNullParameter(perItem, "perItem");
            return new Summary(done, failed, stoppedAt, perItem);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return this.done == summary.done && this.failed == summary.failed && Intrinsics.areEqual(this.stoppedAt, summary.stoppedAt) && Intrinsics.areEqual(this.perItem, summary.perItem);
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.done) * 31) + Integer.hashCode(this.failed)) * 31;
            String str = this.stoppedAt;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.perItem.hashCode();
        }

        public String toString() {
            return "Summary(done=" + this.done + ", failed=" + this.failed + ", stoppedAt=" + this.stoppedAt + ", perItem=" + this.perItem + ")";
        }

        public Summary(int i, int i2, String str, List<Outcome> perItem) {
            Intrinsics.checkNotNullParameter(perItem, "perItem");
            this.done = i;
            this.failed = i2;
            this.stoppedAt = str;
            this.perItem = perItem;
        }

        public final int getDone() {
            return this.done;
        }

        public final int getFailed() {
            return this.failed;
        }

        public final String getStoppedAt() {
            return this.stoppedAt;
        }

        public final List<Outcome> getPerItem() {
            return this.perItem;
        }
    }

    public static /* synthetic */ Object run$default(EachRunner eachRunner, Function1 function1, Function1 function2, Function2 function3, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 100000;
        }
        return eachRunner.run(function1, function2, function3, i, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x025d  */
    /* JADX WARN: Code duplicated, block: B:149:0x024f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x023d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0211 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:23:0x00e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:31:0x0101  */
    /* JADX WARN: Code duplicated, block: B:33:0x011e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x011f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0145  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:79:0x0201  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x020c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0217  */
    /* JADX WARN: Code duplicated, block: B:91:0x022d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0238  */
    /* JADX WARN: Code duplicated, block: B:97:0x0243  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r12v1, types: [com.wangzan101.mika.core.agent.ScrollCursor] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v4, types: [com.wangzan101.mika.core.agent.ScrollCursor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x01e6 -> B:74:0x01ed). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object run(kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.util.List<kotlinx.serialization.json.JsonObject>>, ? extends java.lang.Object> r20, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r21, kotlin.jvm.functions.Function2<? super com.wangzan101.mika.core.agent.EachCursor.Item, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r22, int r23, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.agent.EachRunner.Summary> r24) {
        /*
            Method dump skipped, instruction units count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.EachRunner.run(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
