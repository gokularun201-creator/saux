package com.wangzan101.mika.core.action;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunSink;
import com.wangzan101.mika.core.safety.gate.Irreversible;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.task.TaskService;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: ActionRecorder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0012\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 >2\u00020\u0001:\u0001>B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0013\u001a\u00020\u0006J\u0006\u0010\u0014\u001a\u00020\tJ\u000e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\tJ.\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020,2\u0006\u0010\u001b\u001a\u00020\u001cJk\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\b\u00104\u001a\u0004\u0018\u00010\u00102\b\u00105\u001a\u0004\u0018\u00010\t2\u0006\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u001c2\b\b\u0002\u00109\u001a\u00020\u0006¢\u0006\u0002\u0010:J\u0015\u0010;\u001a\u0004\u0018\u00010\t2\u0006\u0010<\u001a\u00020\n¢\u0006\u0002\u0010=R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006?"}, d2 = {"Lcom/wangzan101/mika/core/action/ActionRecorder;", "", "sink", "Lcom/wangzan101/mika/core/run/record/RunSink;", "clock", "Lkotlin/Function0;", "", "saveScreen", "Lkotlin/Function2;", "", "", "", "<init>", "(Lcom/wangzan101/mika/core/run/record/RunSink;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "shots", "savesScreens", "", "getSavesScreens", "()Z", MainScreenWatch.KEY_NOW, "nextShot", NotificationCompat.CATEGORY_EVENT, "e", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "confirmation", "hit", "Lcom/wangzan101/mika/core/safety/gate/Irreversible;", "decision", "", "value", "lastChangeMark", "getLastChangeMark", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "noteChange", "ledgerMark", "outwardActs", "getOutwardActs", "()I", "approval", "origin", "Lcom/wangzan101/mika/core/action/Origin;", "tool", "risk", "Lcom/wangzan101/mika/core/action/Risk;", "result", "step", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "content", "Lkotlinx/serialization/json/JsonObject;", "extra", "changed", "shotId", "durationMs", TaskService.EXTRA_SOURCE, "callId", "waitMs", "(ILjava/lang/String;Lcom/wangzan101/mika/core/tool/Verb;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Ljava/lang/Boolean;Ljava/lang/Integer;JLjava/lang/String;Ljava/lang/String;J)V", "saveFrame", "png", "([B)Ljava/lang/Integer;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionRecorder {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String HIDDEN_ANSWER = "(用户的回答,不记录)";
    private final Function0<Long> clock;
    private Integer lastChangeMark;
    private int outwardActs;
    private final Function2<Integer, byte[], Unit> saveScreen;
    private int shots;
    private final RunSink sink;

    /* JADX WARN: Multi-variable type inference failed */
    public ActionRecorder(RunSink sink, Function0<Long> clock, Function2<? super Integer, ? super byte[], Unit> function2) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.sink = sink;
        this.clock = clock;
        this.saveScreen = function2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.action.ActionRecorder$1, reason: invalid class name */
    /* JADX INFO: compiled from: ActionRecorder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ ActionRecorder(RunSink runSink, AnonymousClass1 anonymousClass1, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(runSink, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i & 4) != 0 ? null : function2);
    }

    public final boolean getSavesScreens() {
        return this.saveScreen != null;
    }

    public final long now() {
        return this.clock.invoke().longValue();
    }

    public final int nextShot() {
        int i = this.shots + 1;
        this.shots = i;
        return i;
    }

    public final void event(RunEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        try {
            this.sink.event(e);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable unused) {
        }
    }

    public final void confirmation(Irreversible hit, String decision) {
        Intrinsics.checkNotNullParameter(hit, "hit");
        Intrinsics.checkNotNullParameter(decision, "decision");
        event(new RunEvent.Confirmation(this.clock.invoke().longValue(), hit.getAction().name(), RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(hit.getMatched())), null, null, decision));
    }

    public final Integer getLastChangeMark() {
        return this.lastChangeMark;
    }

    public final void noteChange(int ledgerMark) {
        this.lastChangeMark = Integer.valueOf(ledgerMark);
    }

    public final int getOutwardActs() {
        return this.outwardActs;
    }

    public final void approval(Origin origin, String tool, Irreversible hit, Risk risk, String decision) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(hit, "hit");
        Intrinsics.checkNotNullParameter(risk, "risk");
        Intrinsics.checkNotNullParameter(decision, "decision");
        if (Intrinsics.areEqual(decision, "allowed") && risk.getLevel().getOutward()) {
            this.outwardActs++;
        }
        event(new RunEvent.Approval(this.clock.invoke().longValue(), origin.getStep(), origin.getPolicy().getSource(), tool, hit.getAction().name(), RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(hit.getMatched())), risk.getLevel().name(), risk.getPayment(), decision));
    }

    public final void result(int step, String tool, Verb verb, JsonObject content, JsonObject extra, Boolean changed, Integer shotId, long durationMs, String source, String callId, long waitMs) {
        JsonObject content2 = content;
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(content2, "content");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callId, "callId");
        if (verb == Verb.AskUser && content2.containsKey(TaskService.EXTRA_ANSWER)) {
            content2 = new JsonObject(MapsKt.plus(content2, TuplesKt.to(TaskService.EXTRA_ANSWER, JsonElementKt.JsonPrimitive(HIDDEN_ANSWER))));
        }
        JsonObject jsonObjectResult = Redactor.INSTANCE.result(verb, content2);
        if (!extra.isEmpty()) {
            jsonObjectResult = new JsonObject(MapsKt.plus(jsonObjectResult, extra));
        }
        event(new RunEvent.ToolResult(this.clock.invoke().longValue(), step, tool, RunEvent.INSTANCE.clipResult(Redactor.INSTANCE.text(jsonObjectResult.toString())), changed, shotId, durationMs, waitMs, source, callId));
    }

    public final Integer saveFrame(byte[] png) {
        Intrinsics.checkNotNullParameter(png, "png");
        Function2<Integer, byte[], Unit> function2 = this.saveScreen;
        if (function2 == null) {
            return null;
        }
        int iNextShot = nextShot();
        try {
            function2.invoke(Integer.valueOf(iNextShot), png);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable unused) {
        }
        return Integer.valueOf(iNextShot);
    }

    /* JADX INFO: compiled from: ActionRecorder.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/action/ActionRecorder$Companion;", "", "<init>", "()V", "HIDDEN_ANSWER", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
