package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.decision.DecisionModel;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IntentGate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0002\u0014\u0015B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0086@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/agent/IntentGate;", "", "judge", "Lcom/wangzan101/mika/core/model/ChatModel;", "fallback", "decision", "Lcom/wangzan101/mika/core/model/decision/DecisionModel;", "onDecision", "Lkotlin/Function1;", "", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/model/decision/DecisionModel;Lkotlin/jvm/functions/Function1;)V", "assess", "Lcom/wangzan101/mika/core/agent/IntentGate$Intent;", "task", "priorTurns", "", "Lcom/wangzan101/mika/core/agent/Turn;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Intent", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IntentGate {
    public static final long DECISION_TIMEOUT_MS = 10000;
    private final DecisionModel decision;
    private final ChatModel fallback;
    private final ChatModel judge;
    private final Function1<String, Unit> onDecision;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final LinkedHashMap<String, String> OPTIONS = MapsKt.linkedMapOf(TuplesKt.to("DISCUSS", "Explain, assess, plan, or discuss. No current app or website state is needed."), TuplesKt.to("READ", "Fetch current information from an app, website, file, or other live source. Navigation to read is allowed."), TuplesKt.to("ACT", "Create, change, send, purchase, schedule, or otherwise perform an action now."));

    /* JADX INFO: compiled from: IntentGate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/agent/IntentGate$Intent;", "", "<init>", "(Ljava/lang/String;I)V", "Discuss", "Read", "Act", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Intent {
        Discuss,
        Read,
        Act;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Intent> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.IntentGate$assess$1, reason: invalid class name */
    /* JADX INFO: compiled from: IntentGate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.IntentGate", f = "IntentGate.kt", i = {0, 0, 1}, l = {30, 53}, m = "assess", n = {"task", "prior", "messages"}, s = {"L$0", "L$1", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IntentGate.this.assess(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IntentGate(ChatModel judge, ChatModel chatModel, DecisionModel decisionModel, Function1<? super String, Unit> onDecision) {
        Intrinsics.checkNotNullParameter(judge, "judge");
        Intrinsics.checkNotNullParameter(onDecision, "onDecision");
        this.judge = judge;
        this.fallback = chatModel;
        this.decision = decisionModel;
        this.onDecision = onDecision;
    }

    public /* synthetic */ IntentGate(ChatModel chatModel, ChatModel chatModel2, DecisionModel decisionModel, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, (i & 2) != 0 ? null : chatModel2, (i & 4) != 0 ? null : decisionModel, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.agent.IntentGate$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IntentGate._init_$lambda$0((String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0198  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x01d2 A[Catch: CancellationException -> 0x003f, Exception -> 0x01fc, TryCatch #5 {CancellationException -> 0x003f, Exception -> 0x01fc, blocks: (B:13:0x003a, B:85:0x01b7, B:86:0x01cc, B:88:0x01d2, B:90:0x01da, B:91:0x01de, B:82:0x019e), top: B:104:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01ff A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x01b4 -> B:85:0x01b7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object assess(java.lang.String r21, java.util.List<com.wangzan101.mika.core.agent.Turn> r22, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.agent.IntentGate.Intent> r23) {
        /*
            Method dump skipped, instruction units count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.IntentGate.assess(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence assess$lambda$1(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence assess$lambda$6(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: IntentGate.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/agent/IntentGate$Companion;", "", "<init>", "()V", "DECISION_TIMEOUT_MS", "", "OPTIONS", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "parse", "Lcom/wangzan101/mika/core/agent/IntentGate$Intent;", "raw", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Intent parse(String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            String upperCase = StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.trim((CharSequence) raw).toString(), (CharSequence) "`"), (CharSequence) "`")).toString().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            int iHashCode = upperCase.hashCode();
            if (iHashCode != -1905598528) {
                if (iHashCode != 64626) {
                    if (iHashCode == 2511254 && upperCase.equals("READ")) {
                        return Intent.Read;
                    }
                } else if (upperCase.equals("ACT")) {
                    return Intent.Act;
                }
            } else if (upperCase.equals("DISCUSS")) {
                return Intent.Discuss;
            }
            return null;
        }
    }
}
