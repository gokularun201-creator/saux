package com.wangzan101.mika.core.run.trace;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.InferenceProtocol;
import com.wangzan101.mika.core.model.InferenceRequest;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.ReportedTokens;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: RunTrace.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 -2\u00020\u0001:\u0002-.BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0016\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u001d\u001a\u0004\u0018\u00010\nJ\u0014\u0010\u001e\u001a\b\u0018\u00010\u001bR\u00020\u00002\u0006\u0010\u001f\u001a\u00020 J\u0018\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010%J2\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010*\u001a\u00020\n2\b\b\u0002\u0010+\u001a\u00020,R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R!\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0018\u00010\u001bR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/core/run/trace/TraceCall;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "run", "Lcom/wangzan101/mika/core/run/trace/RunTrace;", "step", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "verb", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/core/tool/Verb;", "change", "messages", "", "Lcom/wangzan101/mika/core/model/Message;", "<init>", "(Lcom/wangzan101/mika/core/run/trace/RunTrace;ILcom/wangzan101/mika/core/model/ChatModel;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/List;)V", "getRun", "()Lcom/wangzan101/mika/core/run/trace/RunTrace;", "getStep", "()I", "getModel", "()Lcom/wangzan101/mika/core/model/ChatModel;", "getVerb", "()Lkotlin/jvm/functions/Function1;", "current", "Lcom/wangzan101/mika/core/run/trace/TraceCall$Attempt;", "pendingChange", "takeChange", "sending", "req", "Lcom/wangzan101/mika/core/model/InferenceRequest;", RunFacts.LEGACY_FINISH, "", NotificationCompat.CATEGORY_STATUS, TaskService.KEY_REPLY, "Lcom/wangzan101/mika/core/model/ModelReply;", "begin", "Lcom/wangzan101/mika/core/run/trace/LocalSpan;", "body", "Lkotlinx/serialization/json/JsonObject;", "provider", "protocol", "Lcom/wangzan101/mika/core/model/InferenceProtocol;", "Key", "Attempt", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TraceCall extends AbstractCoroutineContextElement {

    /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Attempt current;
    private final List<Message> messages;
    private final ChatModel model;
    private String pendingChange;
    private final RunTrace run;
    private final int step;
    private final Function1<String, Verb> verb;

    public /* synthetic */ TraceCall(RunTrace runTrace, int i, ChatModel chatModel, Function1 function1, String str, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(runTrace, i, chatModel, function1, str, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final ChatModel getModel() {
        return this.model;
    }

    public final RunTrace getRun() {
        return this.run;
    }

    public final int getStep() {
        return this.step;
    }

    public final Function1<String, Verb> getVerb() {
        return this.verb;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.trace.TraceCall$Key, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RunTrace.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/wangzan101/mika/core/run/trace/TraceCall$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/wangzan101/mika/core/run/trace/TraceCall;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements CoroutineContext.Key<TraceCall> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TraceCall(RunTrace run, int i, ChatModel model, Function1<? super String, ? extends Verb> verb, String str, List<Message> messages) {
        super(INSTANCE);
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(verb, "verb");
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.run = run;
        this.step = i;
        this.model = model;
        this.verb = verb;
        this.messages = messages;
        this.pendingChange = str;
    }

    public final String takeChange() {
        String str = this.pendingChange;
        this.pendingChange = null;
        return str;
    }

    /* JADX INFO: compiled from: RunTrace.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/run/trace/TraceCall$Attempt;", "", "span", "Lcom/wangzan101/mika/core/run/trace/LocalSpan;", "protocol", "Lcom/wangzan101/mika/core/model/InferenceProtocol;", "<init>", "(Lcom/wangzan101/mika/core/run/trace/TraceCall;Lcom/wangzan101/mika/core/run/trace/LocalSpan;Lcom/wangzan101/mika/core/model/InferenceProtocol;)V", "getSpan", "()Lcom/wangzan101/mika/core/run/trace/LocalSpan;", "httpStatus", "", "code", "", "value", "Lcom/wangzan101/mika/core/model/ReportedTokens;", "usage", "getUsage", "()Lcom/wangzan101/mika/core/model/ReportedTokens;", "packet", McpCategory.DATA, "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class Attempt {
        private final InferenceProtocol protocol;
        private final LocalSpan span;
        final /* synthetic */ TraceCall this$0;
        private volatile ReportedTokens usage;

        public Attempt(TraceCall traceCall, LocalSpan span, InferenceProtocol protocol) {
            Intrinsics.checkNotNullParameter(span, "span");
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            this.this$0 = traceCall;
            this.span = span;
            this.protocol = protocol;
        }

        public final LocalSpan getSpan() {
            return this.span;
        }

        public final void httpStatus(int code) {
            this.this$0.getRun().httpStatus$core(this.span, code);
        }

        public final ReportedTokens getUsage() {
            return this.usage;
        }

        public final void packet(String data) {
            Integer cached;
            Character chValueOf;
            JsonObject jsonObject;
            ReportedTokens reportedTokensUsageIn;
            Intrinsics.checkNotNullParameter(data, "data");
            String str = data;
            int i = 0;
            while (true) {
                cached = null;
                if (i >= str.length()) {
                    chValueOf = null;
                    break;
                }
                char cCharAt = str.charAt(i);
                if (!CharsKt.isWhitespace(cCharAt)) {
                    chValueOf = Character.valueOf(cCharAt);
                    break;
                }
                i++;
            }
            if (chValueOf != null && chValueOf.charValue() == '{') {
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) "usage", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "\\u", false, 2, (Object) null)) {
                    try {
                        JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(data);
                        jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                    } catch (IllegalArgumentException unused) {
                    }
                    if (jsonObject == null || (reportedTokensUsageIn = this.protocol.usageIn(jsonObject)) == null) {
                        return;
                    }
                    ReportedTokens reportedTokens = this.usage;
                    Integer input = reportedTokensUsageIn.getInput();
                    if (input == null) {
                        input = reportedTokens != null ? reportedTokens.getInput() : null;
                    }
                    Integer output = reportedTokensUsageIn.getOutput();
                    if (output == null) {
                        output = reportedTokens != null ? reportedTokens.getOutput() : null;
                    }
                    Integer cached2 = reportedTokensUsageIn.getCached();
                    if (cached2 != null) {
                        cached = cached2;
                    } else if (reportedTokens != null) {
                        cached = reportedTokens.getCached();
                    }
                    this.usage = new ReportedTokens(input, output, cached);
                }
            }
        }
    }

    public final Attempt sending(InferenceRequest req) {
        Intrinsics.checkNotNullParameter(req, "req");
        finish("error", null);
        LocalSpan localSpanBegin = begin(req.getPayload(), this.messages, req.getProvider(), req.getProtocol());
        if (localSpanBegin == null) {
            return null;
        }
        Attempt attempt = new Attempt(this, localSpanBegin, req.getProtocol());
        this.current = attempt;
        return attempt;
    }

    public final void finish(String status, final ModelReply reply) {
        Intrinsics.checkNotNullParameter(status, "status");
        Attempt attempt = this.current;
        if (attempt == null) {
            return;
        }
        this.current = null;
        ReportedTokens usage = attempt.getUsage();
        this.run.end$core(attempt.getSpan(), status, usage != null ? usage.getInput() : null, usage != null ? usage.getCached() : null, usage != null ? usage.getOutput() : null, reply != null ? new Function0() { // from class: com.wangzan101.mika.core.run.trace.TraceCall$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TraceCall.finish$lambda$3$lambda$2(reply, this);
            }
        } : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CapturedReply finish$lambda$3$lambda$2(ModelReply modelReply, TraceCall traceCall) {
        return TracePayload.INSTANCE.reply(modelReply, traceCall.verb);
    }

    public static /* synthetic */ LocalSpan begin$default(TraceCall traceCall, JsonObject jsonObject, List list, String str, InferenceProtocol inferenceProtocol, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "openai_compatible";
        }
        if ((i & 8) != 0) {
            inferenceProtocol = InferenceProtocol.Responses;
        }
        return traceCall.begin(jsonObject, list, str, inferenceProtocol);
    }

    public final LocalSpan begin(JsonObject body, List<Message> messages, String provider, InferenceProtocol protocol) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        return this.run.begin$core(this, body, messages, (8 & 8) != 0 ? System.currentTimeMillis() : 0L, provider, protocol);
    }
}
