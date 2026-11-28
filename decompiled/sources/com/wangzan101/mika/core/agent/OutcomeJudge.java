package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: OutcomeJudge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\u0002\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0086@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/agent/OutcomeJudge;", "", "judge", "Lcom/wangzan101/mika/core/model/ChatModel;", "fallback", "timeoutMs", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/model/ChatModel;J)V", "Lcom/wangzan101/mika/core/agent/JudgedOutcome;", TaskService.EXTRA_GOAL, "", TaskService.EXTRA_ANSWER, "priorTurns", "", "Lcom/wangzan101/mika/core/agent/Turn;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OutcomeJudge {
    public static final long DEFAULT_TIMEOUT_MS = 30000;
    private final ChatModel fallback;
    private final ChatModel judge;
    private final long timeoutMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex TAG = new Regex("</?\\s*(request|reply)\\s*>", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.OutcomeJudge$judge$1, reason: invalid class name */
    /* JADX INFO: compiled from: OutcomeJudge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.OutcomeJudge", f = "OutcomeJudge.kt", i = {0, 0}, l = {60}, m = "judge", n = {"messages", "candidate"}, s = {"L$0", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OutcomeJudge.this.judge(null, null, null, this);
        }
    }

    public OutcomeJudge(ChatModel judge, ChatModel chatModel, long j) {
        Intrinsics.checkNotNullParameter(judge, "judge");
        this.judge = judge;
        this.fallback = chatModel;
        this.timeoutMs = j;
    }

    public /* synthetic */ OutcomeJudge(ChatModel chatModel, ChatModel chatModel2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, (i & 2) != 0 ? null : chatModel2, (i & 4) != 0 ? 30000L : j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object judge$default(OutcomeJudge outcomeJudge, String str, String str2, List list, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return outcomeJudge.judge(str, str2, list, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x011a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0138 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0140  */
    /* JADX WARN: Code duplicated, block: B:53:0x014d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0136 -> B:46:0x0139). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object judge(java.lang.String r18, java.lang.String r19, java.util.List<com.wangzan101.mika.core.agent.Turn> r20, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.agent.JudgedOutcome> r21) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.OutcomeJudge.judge(java.lang.String, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence judge$lambda$0(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: OutcomeJudge.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\tJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/agent/OutcomeJudge$Companion;", "", "<init>", "()V", "DEFAULT_TIMEOUT_MS", "", "TAG", "Lkotlin/text/Regex;", "untag", "", "s", "parse", "Lcom/wangzan101/mika/core/agent/JudgedOutcome;", "raw", "of", "json", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String untag(String s) {
            return OutcomeJudge.TAG.replace(s, "");
        }

        public final JudgedOutcome parse(String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            String str = raw;
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, AbstractJsonLexerKt.END_OBJ, 0, false, 6, (Object) null);
            while (true) {
                for (int i = iLastIndexOf$default; i >= 0; i = -1) {
                    int iLastIndexOf$default2 = StringsKt.lastIndexOf$default((CharSequence) str, AbstractJsonLexerKt.BEGIN_OBJ, i, false, 4, (Object) null);
                    while (iLastIndexOf$default2 >= 0) {
                        String strSubstring = raw.substring(iLastIndexOf$default2, i + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        JudgedOutcome judgedOutcomeOf = of(strSubstring);
                        if (judgedOutcomeOf != null) {
                            return judgedOutcomeOf;
                        }
                        iLastIndexOf$default2 = iLastIndexOf$default2 == 0 ? -1 : StringsKt.lastIndexOf$default((CharSequence) str, AbstractJsonLexerKt.BEGIN_OBJ, iLastIndexOf$default2 - 1, false, 4, (Object) null);
                    }
                    if (i != 0) {
                        iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, AbstractJsonLexerKt.END_OBJ, i - 1, false, 4, (Object) null);
                    }
                }
                return null;
            }
        }

        private final JudgedOutcome of(String json) {
            Object objM9749constructorimpl;
            String lowerCase;
            String contentOrNull;
            String contentOrNull2;
            String string;
            String string2 = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(json);
                objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
            if (jsonObject == null) {
                return null;
            }
            RunOutcome.Companion companion4 = RunOutcome.INSTANCE;
            Object obj = jsonObject.get((Object) "outcome");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (string = StringsKt.trim((CharSequence) contentOrNull2).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            RunOutcome runOutcomeOfWire = companion4.ofWire(lowerCase);
            if (runOutcomeOfWire != null) {
                RunOutcome runOutcome = runOutcomeOfWire != RunOutcome.Unknown ? runOutcomeOfWire : null;
                if (runOutcome != null) {
                    Object obj2 = jsonObject.get((Object) HelperHandoff.KEY_REASON);
                    JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                    if (jsonPrimitive2 != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
                        string2 = StringsKt.trim((CharSequence) contentOrNull).toString();
                    }
                    return new JudgedOutcome(runOutcome, string2 == null ? "" : string2, null, 4, null);
                }
            }
            return null;
        }
    }
}
