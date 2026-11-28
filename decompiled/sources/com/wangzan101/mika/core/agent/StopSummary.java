package com.wangzan101.mika.core.agent;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.calls.CallPolicy;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolsKt;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: StopSummary.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJZ\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00122\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0012H\u0086@¢\u0006\u0002\u0010\u0014R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/agent/StopSummary;", "", "writer", "Lcom/wangzan101/mika/core/model/ChatModel;", "fallback", "timeoutMs", "", "language", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/model/ChatModel;JLjava/lang/String;)V", "summarize", TaskService.EXTRA_GOAL, "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "draft", "label", "Lkotlin/Function1;", "appLabel", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StopSummary {
    public static final long DEFAULT_TIMEOUT_MS = 12000;
    private static final int DRAFT_CHARS = 1200;
    private static final int MAX_LINES = 60;
    private static final int MAX_READS = 2;
    private static final int MAX_REPLY = 1200;
    private static final int NOTE_CHARS = 120;
    private static final int READ_CHARS = 800;
    private static final String SITE_PREFIX = "网站 ";
    private final ChatModel fallback;
    private final String language;
    private final long timeoutMs;
    private final ChatModel writer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex TAG = new Regex("</?\\s*(request|actions|acceptance|progress|last_read|draft)\\s*>", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.StopSummary$summarize$1, reason: invalid class name */
    /* JADX INFO: compiled from: StopSummary.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.StopSummary", f = "StopSummary.kt", i = {0, 0, 0, 0, 0}, l = {54}, m = "summarize", n = {TaskService.EXTRA_GOAL, "events", "draft", "label", "appLabel"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StopSummary.this.summarize(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String summarize$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String summarize$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public StopSummary(ChatModel chatModel, ChatModel chatModel2, long j, String str) {
        this.writer = chatModel;
        this.fallback = chatModel2;
        this.timeoutMs = j;
        this.language = str;
    }

    public /* synthetic */ StopSummary(ChatModel chatModel, ChatModel chatModel2, long j, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, (i & 2) != 0 ? null : chatModel2, (i & 4) != 0 ? DEFAULT_TIMEOUT_MS : j, (i & 8) != 0 ? null : str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object summarize(String str, List<? extends RunEvent> list, String str2, Function1<? super String, String> function1, Function1<? super String, String> function2, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        String str3;
        List<? extends RunEvent> list2;
        Function1<? super String, String> function3;
        Function1<? super String, String> function4;
        Object objWithTimeoutOrNull;
        String str4;
        String str5;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(INSTANCE.facts(str, list, str2, function1, function2, this.language))), Author.User, false, 8, null));
            String strRole = Prompts.INSTANCE.role("stop_summary");
            StopPhrase stopPhraseForLanguage = StopPhrases.INSTANCE.forLanguage(this.language);
            if (!stopPhraseForLanguage.isChinese()) {
                strRole = StringsKt.replace$default(strRole, "例:\n已经停下。停止前:\n- 打开了设置,看完了「网络和互联网」「蓝牙」两页:网络页有 WLAN、移动网络、热点,蓝牙页有配对新设备、已连接的设备。\n- 「显示」「声音」两页还没看。", stopPhraseForLanguage.getExample(), false, 4, (Object) null);
            }
            String strLanguageDirective = SystemPrompt.INSTANCE.languageDirective(this.language);
            if (strLanguageDirective != null && (str5 = strLanguageDirective + "\n\n" + strRole) != null) {
                strRole = str5;
            }
            long j = this.timeoutMs;
            StopSummary$summarize$written$1 stopSummary$summarize$written$1 = new StopSummary$summarize$written$1(this, strRole, listListOf, null);
            str3 = str;
            anonymousClass1.L$0 = str3;
            list2 = list;
            anonymousClass1.L$1 = list2;
            anonymousClass1.L$2 = str2;
            function3 = function1;
            anonymousClass1.L$3 = function3;
            function4 = function2;
            anonymousClass1.L$4 = function4;
            anonymousClass1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, stopSummary$summarize$written$1, anonymousClass1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            str4 = str2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Function1<? super String, String> function5 = (Function1) anonymousClass1.L$4;
            Function1<? super String, String> function6 = (Function1) anonymousClass1.L$3;
            str4 = (String) anonymousClass1.L$2;
            list2 = (List) anonymousClass1.L$1;
            String str6 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            function4 = function5;
            function3 = function6;
            objWithTimeoutOrNull = obj;
            str3 = str6;
        }
        String str7 = (String) objWithTimeoutOrNull;
        return str7 == null ? INSTANCE.plain(str3, list2, str4, function3, function4, this.language) : str7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object summarize$default(StopSummary stopSummary, String str, List list, String str2, Function1 function1, Function1 function2, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.core.agent.StopSummary$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return StopSummary.summarize$lambda$0((String) obj2);
                }
            };
        }
        Function1 function3 = function1;
        if ((i & 16) != 0) {
            function2 = new Function1() { // from class: com.wangzan101.mika.core.agent.StopSummary$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return StopSummary.summarize$lambda$1((String) obj2);
                }
            };
        }
        return stopSummary.summarize(str, list, str2, function3, function2, continuation);
    }

    /* JADX INFO: compiled from: StopSummary.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J^\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00172\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0013J^\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00172\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0013J&\u0010\u001b\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001c\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0017H\u0002J&\u0010\u001d\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001c\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0017H\u0002J\u001e\u0010\u001f\u001a\u00020\u00132\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010!\u001a\u00020\u0007H\u0002J\u001e\u0010\"\u001a\u00020\u00132\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010!\u001a\u00020\u0007H\u0002J\"\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00130$2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0014\u0010%\u001a\u0004\u0018\u00010\u00132\b\u0010&\u001a\u0004\u0018\u00010\u0013H\u0002J\u001a\u0010'\u001a\u0004\u0018\u00010\u00132\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u000eH\u0002J\u0010\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0013H\u0002J\u0014\u0010/\u001a\u00020\u0013*\u00020\u00132\u0006\u0010!\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/wangzan101/mika/core/agent/StopSummary$Companion;", "", "<init>", "()V", "DEFAULT_TIMEOUT_MS", "", "MAX_REPLY", "", "MAX_LINES", "MAX_READS", "READ_CHARS", "NOTE_CHARS", "DRAFT_CHARS", "worthSaying", "", "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "draft", "", "facts", TaskService.EXTRA_GOAL, "label", "Lkotlin/Function1;", "appLabel", "language", "plain", "where", "target", "placeOf", "SITE_PREFIX", "list", "items", "max", "listOverflow", "notes", "", HelperHandoff.KEY_REASON, "argsJson", NotificationCompat.CATEGORY_PROGRESS, "c", "Lcom/wangzan101/mika/core/run/record/RunEvent$Criteria;", "isZh", "TAG", "Lkotlin/text/Regex;", "untag", "s", "clip", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String facts$lambda$1(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String facts$lambda$2(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String plain$lambda$18(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String plain$lambda$19(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        private Companion() {
        }

        public final boolean worthSaying(List<? extends RunEvent> events, String draft) {
            String str;
            Intrinsics.checkNotNullParameter(events, "events");
            List<? extends RunEvent> list = events;
            if ((list instanceof Collection) && list.isEmpty()) {
                str = draft;
                if (str != null) {
                }
                return false;
            }
            for (RunEvent runEvent : list) {
                if (!(runEvent instanceof RunEvent.Activity)) {
                    if (runEvent instanceof RunEvent.Criteria) {
                        RunEvent.Criteria criteria = (RunEvent.Criteria) runEvent;
                        if (!criteria.getCriteria().isEmpty() || criteria.getProgress() != null) {
                        }
                    }
                }
            }
            str = draft;
            if (str != null || StringsKt.isBlank(str)) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String facts$default(Companion companion, String str, List list, String str2, Function1 function1, Function1 function2, String str3, int i, Object obj) {
            if ((i & 8) != 0) {
                function1 = new Function1() { // from class: com.wangzan101.mika.core.agent.StopSummary$Companion$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return StopSummary.Companion.facts$lambda$1((String) obj2);
                    }
                };
            }
            Function1 function3 = function1;
            if ((i & 16) != 0) {
                function2 = new Function1() { // from class: com.wangzan101.mika.core.agent.StopSummary$Companion$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return StopSummary.Companion.facts$lambda$2((String) obj2);
                    }
                };
            }
            Function1 function4 = function2;
            if ((i & 32) != 0) {
                str3 = null;
            }
            return companion.facts(str, list, str2, function3, function4, str3);
        }

        public final String facts(String goal, List<? extends RunEvent> events, String draft, Function1<? super String, String> label, Function1<? super String, String> appLabel, String language) {
            Object objPrevious;
            String string;
            RunEvent.Criteria criteria;
            List listListOfNotNull;
            StringBuilder sb;
            StringBuilder sbAppend;
            String str;
            Function1<? super String, String> label2 = label;
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(events, "events");
            Intrinsics.checkNotNullParameter(label2, "label");
            Intrinsics.checkNotNullParameter(appLabel, "appLabel");
            char c = 0;
            char c2 = 1;
            boolean z = language == null || StringsKt.startsWith(language, "zh", true);
            Map<Integer, String> mapNotes = notes(events);
            List arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            List<? extends RunEvent> list = events;
            ArrayList<RunEvent.Activity> arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof RunEvent.Activity) {
                    arrayList2.add(obj);
                }
            }
            String str2 = null;
            for (RunEvent.Activity activity : arrayList2) {
                String target = activity.getTarget();
                String strWhere = target != null ? StopSummary.INSTANCE.where(target, appLabel) : null;
                String[] strArr = new String[3];
                strArr[c] = label2.invoke(activity.getLabel());
                strArr[c2] = strWhere;
                String title = activity.getTitle();
                if (title == null || StringsKt.isBlank(title)) {
                    title = null;
                }
                strArr[2] = title;
                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null);
                if (z) {
                    String[] strArr2 = new String[2];
                    strArr2[c] = (!activity.getOutward() || activity.getFailed()) ? null : "对外发出";
                    strArr2[c2] = activity.getFailed() ? "没成功" : null;
                    listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr2);
                } else {
                    String[] strArr3 = new String[2];
                    strArr3[c] = (!activity.getOutward() || activity.getFailed()) ? null : "sent externally";
                    strArr3[c2] = activity.getFailed() ? "failed" : null;
                    listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr3);
                }
                String string2 = z ? "第 " + activity.getStep() + " 步 " + strJoinToString$default + (listListOfNotNull.isEmpty() ? "" : "(" + CollectionsKt.joinToString$default(listListOfNotNull, "、", null, null, 0, null, null, 62, null) + ")") : "Step " + activity.getStep() + StringUtils.SPACE + strJoinToString$default + (listListOfNotNull.isEmpty() ? "" : " (" + CollectionsKt.joinToString$default(listListOfNotNull, ", ", null, null, 0, null, null, 62, null) + ")");
                if (!Intrinsics.areEqual(activity.getKind(), "observe") || !Intrinsics.areEqual(string2, str2)) {
                    str2 = Intrinsics.areEqual(activity.getKind(), "observe") ? string2 : null;
                    String str3 = mapNotes.get(Integer.valueOf(activity.getStep()));
                    if (str3 == null || !linkedHashSet.add(Integer.valueOf(activity.getStep()))) {
                        str3 = null;
                    }
                    List list2 = arrayList;
                    if (str3 != null) {
                        if (z) {
                            sb = new StringBuilder();
                            sbAppend = sb.append(string2);
                            str = " —— 用意:";
                        } else {
                            sb = new StringBuilder();
                            sbAppend = sb.append(string2);
                            str = " — Intent: ";
                        }
                        string2 = sbAppend.append(str).append(str3).toString();
                    }
                    list2.add(string2);
                }
                label2 = label;
                c = 0;
                c2 = 1;
            }
            if (arrayList.size() > 60) {
                arrayList = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection<? extends String>) CollectionsKt.take(arrayList, 20), "…(中间省略 " + (arrayList.size() - 60) + " 件)…"), (Iterable) CollectionsKt.takeLast(arrayList, 40));
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof RunEvent.Observed) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : arrayList3) {
                RunEvent.Observed observed = (RunEvent.Observed) obj3;
                if (Intrinsics.areEqual(observed.getKind(), ObsKind.Read.getWire()) && !StringsKt.isBlank(observed.getText())) {
                    arrayList4.add(obj3);
                }
            }
            List listTakeLast = CollectionsKt.takeLast(arrayList4, 2);
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTakeLast, 10));
            Iterator it = listTakeLast.iterator();
            while (it.hasNext()) {
                arrayList5.add(StopSummary.INSTANCE.clip(((RunEvent.Observed) it.next()).getText(), 800));
            }
            ArrayList arrayList6 = arrayList5;
            ArrayList arrayList7 = new ArrayList();
            for (Object obj4 : list) {
                if (obj4 instanceof RunEvent.Criteria) {
                    arrayList7.add(obj4);
                }
            }
            ArrayList arrayList8 = arrayList7;
            ListIterator listIterator = arrayList8.listIterator(arrayList8.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                criteria = (RunEvent.Criteria) objPrevious;
                if (!criteria.getCriteria().isEmpty()) {
                    break;
                }
            } while (criteria.getProgress() == null);
            RunEvent.Criteria criteria2 = (RunEvent.Criteria) objPrevious;
            String str4 = z ? "(还没做任何操作)" : "(No actions taken yet)";
            StringBuilder sb2 = new StringBuilder("<request>\n");
            sb2.append(StopSummary.INSTANCE.untag(goal)).append("\n</request>\n\n<actions>\n");
            Companion companion = StopSummary.INSTANCE;
            String strJoinToString$default2 = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
            if (strJoinToString$default2.length() != 0) {
                str4 = strJoinToString$default2;
            }
            sb2.append(companion.untag(str4)).append("\n</actions>");
            if (criteria2 != null) {
                if (!criteria2.getCriteria().isEmpty()) {
                    sb2.append("\n\n<acceptance>\n").append(StopSummary.INSTANCE.untag(CollectionsKt.joinToString$default(criteria2.getCriteria(), StringUtils.LF, null, null, 0, null, null, 62, null))).append("\n</acceptance>");
                }
                String strProgress = StopSummary.INSTANCE.progress(criteria2, z);
                if (strProgress != null) {
                    sb2.append("\n\n<progress>\n").append(StopSummary.INSTANCE.untag(strProgress)).append("\n</progress>");
                }
            }
            if (!arrayList6.isEmpty()) {
                sb2.append("\n\n<last_read>\n").append(StopSummary.INSTANCE.untag(CollectionsKt.joinToString$default(arrayList6, "\n----\n", null, null, 0, null, null, 62, null))).append("\n</last_read>");
            }
            if (draft != null && (string = StringsKt.trim((CharSequence) draft).toString()) != null) {
                String str5 = string.length() > 0 ? string : null;
                if (str5 != null) {
                    sb2.append("\n\n<draft>\n").append(StopSummary.INSTANCE.untag(StopSummary.INSTANCE.clip(str5, CallPolicy.MAX_PROMPT_CHARS))).append("\n</draft>");
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String plain$default(Companion companion, String str, List list, String str2, Function1 function1, Function1 function2, String str3, int i, Object obj) {
            if ((i & 8) != 0) {
                function1 = new Function1() { // from class: com.wangzan101.mika.core.agent.StopSummary$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return StopSummary.Companion.plain$lambda$18((String) obj2);
                    }
                };
            }
            Function1 function3 = function1;
            if ((i & 16) != 0) {
                function2 = new Function1() { // from class: com.wangzan101.mika.core.agent.StopSummary$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return StopSummary.Companion.plain$lambda$19((String) obj2);
                    }
                };
            }
            Function1 function4 = function2;
            if ((i & 32) != 0) {
                str3 = null;
            }
            return companion.plain(str, list, str2, function3, function4, str3);
        }

        public final String plain(String goal, List<? extends RunEvent> events, String draft, final Function1<? super String, String> label, Function1<? super String, String> appLabel, String language) {
            int i;
            Object objPrevious;
            String string;
            String string2;
            RunEvent.Criteria criteria;
            String strJoinToString$default;
            String title;
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(events, "events");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(appLabel, "appLabel");
            List<? extends RunEvent> list = events;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof RunEvent.Activity) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            Map<Integer, String> mapNotes = notes(events);
            ArrayList arrayList3 = new ArrayList();
            StopPhrase stopPhraseForLanguage = StopPhrases.INSTANCE.forLanguage(language);
            boolean zIsChinese = stopPhraseForLanguage.isChinese();
            ArrayList arrayList4 = arrayList2;
            ArrayList arrayList5 = new ArrayList();
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                String target = ((RunEvent.Activity) it.next()).getTarget();
                String strPlaceOf = target != null ? StopSummary.INSTANCE.placeOf(target, appLabel) : null;
                if (strPlaceOf != null) {
                    arrayList5.add(strPlaceOf);
                }
            }
            List<String> listDistinct = CollectionsKt.distinct(arrayList5);
            ArrayList arrayList6 = new ArrayList();
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                RunEvent.Activity activity = (RunEvent.Activity) next;
                Iterator it3 = it2;
                if (Intrinsics.areEqual(activity.getKind(), "observe") && !activity.getFailed() && (title = activity.getTitle()) != null && !StringsKt.isBlank(title)) {
                    arrayList6.add(next);
                }
                it2 = it3;
            }
            ArrayList arrayList7 = arrayList6;
            ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
            Iterator it4 = arrayList7.iterator();
            while (it4.hasNext()) {
                RunEvent.Activity activity2 = (RunEvent.Activity) it4.next();
                if (zIsChinese) {
                    String[] strArr = new String[2];
                    String target2 = activity2.getTarget();
                    strArr[0] = target2 != null ? StopSummary.INSTANCE.where(target2, appLabel) : null;
                    strArr[1] = activity2.getTitle();
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), "的", null, null, 0, null, null, 62, null);
                } else {
                    String[] strArr2 = new String[2];
                    String target3 = activity2.getTarget();
                    strArr2[0] = target3 != null ? StopSummary.INSTANCE.where(target3, appLabel) : null;
                    strArr2[1] = activity2.getTitle();
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr2), " · ", null, null, 0, null, null, 62, null);
                }
                arrayList8.add(strJoinToString$default);
                it4 = it4;
                stopPhraseForLanguage = stopPhraseForLanguage;
            }
            StopPhrase stopPhrase = stopPhraseForLanguage;
            List<String> listDistinct2 = CollectionsKt.distinct(arrayList8);
            ArrayList arrayList9 = new ArrayList();
            Iterator it5 = arrayList4.iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                RunEvent.Activity activity3 = (RunEvent.Activity) next2;
                Iterator it6 = it5;
                if (!Intrinsics.areEqual(activity3.getKind(), "observe") && !activity3.getFailed() && !activity3.getOutward()) {
                    arrayList9.add(next2);
                }
                it5 = it6;
            }
            final ArrayList arrayList10 = arrayList9;
            Map mapEachCount = GroupingKt.eachCount(new Grouping<RunEvent.Activity, String>() { // from class: com.wangzan101.mika.core.agent.StopSummary$Companion$plain$$inlined$groupingBy$1
                @Override // kotlin.collections.Grouping
                public Iterator<RunEvent.Activity> sourceIterator() {
                    return arrayList10.iterator();
                }

                @Override // kotlin.collections.Grouping
                public String keyOf(RunEvent.Activity element) {
                    return (String) label.invoke(element.getLabel());
                }
            });
            ArrayList arrayList11 = new ArrayList();
            for (Object obj2 : arrayList4) {
                RunEvent.Activity activity4 = (RunEvent.Activity) obj2;
                if (activity4.getOutward() && !activity4.getFailed()) {
                    arrayList11.add(obj2);
                }
            }
            ArrayList arrayList12 = arrayList11;
            if ((arrayList4 instanceof Collection) && arrayList4.isEmpty()) {
                i = 0;
            } else {
                Iterator it7 = arrayList4.iterator();
                i = 0;
                while (it7.hasNext()) {
                    if (((RunEvent.Activity) it7.next()).getFailed() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            ArrayList arrayList13 = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof RunEvent.Criteria) {
                    arrayList13.add(obj3);
                }
            }
            ArrayList arrayList14 = arrayList13;
            ListIterator listIterator = arrayList14.listIterator(arrayList14.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                criteria = (RunEvent.Criteria) objPrevious;
                if (!criteria.getCriteria().isEmpty()) {
                    break;
                }
            } while (criteria.getProgress() == null);
            RunEvent.Criteria criteria2 = (RunEvent.Criteria) objPrevious;
            if (zIsChinese) {
                if (!listDistinct.isEmpty()) {
                    arrayList3.add("去过:" + list(listDistinct, 4));
                }
                if (!listDistinct2.isEmpty()) {
                    arrayList3.add("看过:" + list(listDistinct2, 4));
                }
                if (!mapEachCount.isEmpty()) {
                    arrayList3.add("做过:" + CollectionsKt.joinToString$default(mapEachCount.entrySet(), "、", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.StopSummary$Companion$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return StopSummary.Companion.plain$lambda$31((Map.Entry) obj4);
                        }
                    }, 30, null));
                }
                if (criteria2 != null) {
                    if (!criteria2.getCriteria().isEmpty()) {
                        arrayList3.add("验收:" + CollectionsKt.joinToString$default(criteria2.getCriteria(), "；", null, null, 0, null, null, 62, null));
                    }
                    String strProgress = StopSummary.INSTANCE.progress(criteria2, zIsChinese);
                    if (strProgress != null) {
                        arrayList3.add("已确认进度:" + strProgress);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
                if (!arrayList12.isEmpty()) {
                    ArrayList arrayList15 = arrayList12;
                    ArrayList arrayList16 = new ArrayList();
                    Iterator it8 = arrayList15.iterator();
                    while (it8.hasNext()) {
                        String target4 = ((RunEvent.Activity) it8.next()).getTarget();
                        String strPlaceOf2 = target4 != null ? StopSummary.INSTANCE.placeOf(target4, appLabel) : null;
                        if (strPlaceOf2 != null) {
                            arrayList16.add(strPlaceOf2);
                        }
                    }
                    List listDistinct3 = CollectionsKt.distinct(arrayList16);
                    ArrayList arrayList17 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList15, 10));
                    Iterator it9 = arrayList15.iterator();
                    while (it9.hasNext()) {
                        arrayList17.add(Integer.valueOf(((RunEvent.Activity) it9.next()).getStep()));
                    }
                    List listDistinct4 = CollectionsKt.distinct(arrayList17);
                    ArrayList arrayList18 = new ArrayList();
                    Iterator it10 = listDistinct4.iterator();
                    while (it10.hasNext()) {
                        String str = mapNotes.get(Integer.valueOf(((Number) it10.next()).intValue()));
                        if (str != null) {
                            arrayList18.add(str);
                        }
                    }
                    List<String> listDistinct5 = CollectionsKt.distinct(arrayList18);
                    arrayList3.add("对外发出了 " + arrayList12.size() + " 次" + (listDistinct3.isEmpty() ? "" : "(" + CollectionsKt.joinToString$default(listDistinct3, "、", null, null, 0, null, null, 62, null) + ")") + (listDistinct5.isEmpty() ? "" : ":" + list(listDistinct5, 5)));
                }
                if (i > 0) {
                    arrayList3.add("有 " + i + " 步没成功");
                }
                if (draft != null && (string2 = StringsKt.trim((CharSequence) draft).toString()) != null) {
                    String str2 = string2.length() > 0 ? string2 : null;
                    if (str2 != null) {
                        arrayList3.add("停下时正在写:" + StopSummary.INSTANCE.clip(str2, 200));
                        Unit unit3 = Unit.INSTANCE;
                        Unit unit4 = Unit.INSTANCE;
                    }
                }
                List listListOf = CollectionsKt.listOf((Object[]) new String[]{arrayList2.isEmpty() ? stopPhrase.getHeadEmpty() : stopPhrase.getHeadWithActs(), CollectionsKt.joinToString$default(arrayList3, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.StopSummary$Companion$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return StopSummary.Companion.plain$lambda$40((String) obj4);
                    }
                }, 30, null), (criteria2 == null || !criteria2.getComplete()) ? stopPhrase.getTailIncomplete().invoke(clip(StringsKt.trim((CharSequence) goal).toString(), 40)) : stopPhrase.getTailComplete().invoke(clip(StringsKt.trim((CharSequence) goal).toString(), 40))});
                ArrayList arrayList19 = new ArrayList();
                for (Object obj4 : listListOf) {
                    if (((String) obj4).length() > 0) {
                        arrayList19.add(obj4);
                    }
                }
                return CollectionsKt.joinToString$default(arrayList19, StringUtils.LF, null, null, 0, null, null, 62, null);
            }
            if (!listDistinct.isEmpty()) {
                arrayList3.add(stopPhrase.getVisited() + listOverflow(listDistinct, 4));
            }
            if (!listDistinct2.isEmpty()) {
                arrayList3.add(stopPhrase.getObserved() + listOverflow(listDistinct2, 4));
            }
            if (!mapEachCount.isEmpty()) {
                arrayList3.add(stopPhrase.getActions() + CollectionsKt.joinToString$default(mapEachCount.entrySet(), ", ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.StopSummary$Companion$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return StopSummary.Companion.plain$lambda$42((Map.Entry) obj5);
                    }
                }, 30, null));
            }
            if (criteria2 != null) {
                if (!criteria2.getCriteria().isEmpty()) {
                    arrayList3.add("Criteria: " + CollectionsKt.joinToString$default(criteria2.getCriteria(), "; ", null, null, 0, null, null, 62, null));
                }
                String strProgress2 = StopSummary.INSTANCE.progress(criteria2, zIsChinese);
                if (strProgress2 != null) {
                    arrayList3.add(stopPhrase.getConfirmedProgress() + strProgress2);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
            }
            if (!arrayList12.isEmpty()) {
                ArrayList arrayList20 = arrayList12;
                ArrayList arrayList21 = new ArrayList();
                Iterator it11 = arrayList20.iterator();
                while (it11.hasNext()) {
                    String target5 = ((RunEvent.Activity) it11.next()).getTarget();
                    String strPlaceOf3 = target5 != null ? StopSummary.INSTANCE.placeOf(target5, appLabel) : null;
                    if (strPlaceOf3 != null) {
                        arrayList21.add(strPlaceOf3);
                    }
                }
                List listDistinct6 = CollectionsKt.distinct(arrayList21);
                ArrayList arrayList22 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList20, 10));
                Iterator it12 = arrayList20.iterator();
                while (it12.hasNext()) {
                    arrayList22.add(Integer.valueOf(((RunEvent.Activity) it12.next()).getStep()));
                }
                List listDistinct7 = CollectionsKt.distinct(arrayList22);
                ArrayList arrayList23 = new ArrayList();
                Iterator it13 = listDistinct7.iterator();
                while (it13.hasNext()) {
                    String str3 = mapNotes.get(Integer.valueOf(((Number) it13.next()).intValue()));
                    if (str3 != null) {
                        arrayList23.add(str3);
                    }
                }
                List<String> listDistinct8 = CollectionsKt.distinct(arrayList23);
                arrayList3.add(stopPhrase.getExternalSent() + arrayList12.size() + (listDistinct6.isEmpty() ? "" : " (" + CollectionsKt.joinToString$default(listDistinct6, ", ", null, null, 0, null, null, 62, null) + ")") + (listDistinct8.isEmpty() ? "" : ": " + listOverflow(listDistinct8, 5)));
            }
            if (i > 0) {
                arrayList3.add(i + StringUtils.SPACE + stopPhrase.getStepsFailed());
            }
            if (draft != null && (string = StringsKt.trim((CharSequence) draft).toString()) != null) {
                String str4 = string.length() > 0 ? string : null;
                if (str4 != null) {
                    arrayList3.add(stopPhrase.getDrafting() + StopSummary.INSTANCE.clip(str4, 200));
                    Unit unit7 = Unit.INSTANCE;
                    Unit unit8 = Unit.INSTANCE;
                }
            }
            List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{arrayList2.isEmpty() ? stopPhrase.getHeadEmpty() : stopPhrase.getHeadWithActs(), CollectionsKt.joinToString$default(arrayList3, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.StopSummary$Companion$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return StopSummary.Companion.plain$lambda$51((String) obj5);
                }
            }, 30, null), (criteria2 == null || !criteria2.getComplete()) ? stopPhrase.getTailIncomplete().invoke(clip(StringsKt.trim((CharSequence) goal).toString(), 40)) : stopPhrase.getTailComplete().invoke(clip(StringsKt.trim((CharSequence) goal).toString(), 40))});
            ArrayList arrayList24 = new ArrayList();
            for (Object obj5 : listListOf2) {
                if (((String) obj5).length() > 0) {
                    arrayList24.add(obj5);
                }
            }
            return CollectionsKt.joinToString$default(arrayList24, StringUtils.LF, null, null, 0, null, null, 62, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence plain$lambda$31(Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "<destruct>");
            String str = (String) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            return iIntValue > 1 ? str + StringUtils.SPACE + iIntValue + " 次" : str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence plain$lambda$40(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return "- " + it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence plain$lambda$42(Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "<destruct>");
            String str = (String) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            return iIntValue > 1 ? str + " (" + iIntValue + ")" : str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence plain$lambda$51(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return "- " + it;
        }

        private final String where(String target, Function1<? super String, String> appLabel) {
            String str = target;
            if (StringsKt.isBlank(str)) {
                target = null;
            } else if (StringsKt.startsWith$default(target, "网站 ", false, 2, (Object) null)) {
                target = StringsKt.trim((CharSequence) StringsKt.removePrefix(target, (CharSequence) "网站 ")).toString();
            } else if (ToolsKt.getPACKAGE_NAME_RE().matches(str)) {
                target = appLabel.invoke(target);
            }
            String str2 = target;
            if (str2 == null || StringsKt.isBlank(str2)) {
                return null;
            }
            return target;
        }

        private final String placeOf(String target, Function1<? super String, String> appLabel) {
            if (StringsKt.startsWith$default(target, "网站 ", false, 2, (Object) null) || ToolsKt.getPACKAGE_NAME_RE().matches(target)) {
                return where(target, appLabel);
            }
            return null;
        }

        private final String list(List<String> items, int max) {
            String str;
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(items, max), "、", null, null, 0, null, null, 62, null);
            if (items.size() > max) {
                str = " 等 " + items.size() + " 处";
            } else {
                str = "";
            }
            return strJoinToString$default + str;
        }

        private final String listOverflow(List<String> items, int max) {
            String str;
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(items, max), ", ", null, null, 0, null, null, 62, null);
            if (items.size() > max) {
                str = " (+" + (items.size() - max) + ")";
            } else {
                str = "";
            }
            return strJoinToString$default + str;
        }

        private final Map<Integer, String> notes(List<? extends RunEvent> events) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList<RunEvent.ModelReply> arrayList = new ArrayList();
            for (Object obj : events) {
                if (obj instanceof RunEvent.ModelReply) {
                    arrayList.add(obj);
                }
            }
            for (RunEvent.ModelReply modelReply : arrayList) {
                if (modelReply.getActed() && modelReply.getTool() != null) {
                    String string = StringsKt.trim((CharSequence) modelReply.getText()).toString();
                    if (string.length() == 0) {
                        string = null;
                    }
                    String strReason = string;
                    if (strReason == null) {
                        strReason = reason(modelReply.getArgsJson());
                    }
                    if (strReason != null) {
                        String str = !StringsKt.isBlank(strReason) ? strReason : null;
                        if (str != null) {
                            linkedHashMap.put(Integer.valueOf(modelReply.getStep()), StopSummary.INSTANCE.clip(StringsKt.replace$default(str, '\n', ' ', false, 4, (Object) null), 120));
                        }
                    }
                }
            }
            return linkedHashMap;
        }

        private final String reason(String argsJson) {
            Object objM9749constructorimpl;
            String contentOrNull;
            if (argsJson == null) {
                return null;
            }
            Companion companion = StopSummary.INSTANCE;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(argsJson);
                JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) HelperHandoff.KEY_REASON) : null;
                objM9749constructorimpl = Result.m9749constructorimpl(jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            JsonPrimitive jsonPrimitive = (JsonPrimitive) objM9749constructorimpl;
            if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                return null;
            }
            return StringsKt.trim((CharSequence) contentOrNull).toString();
        }

        private final String progress(RunEvent.Criteria c, boolean isZh) {
            String string;
            StringBuilder sbAppend;
            String str;
            Set<Integer> confirmedIds = c.getConfirmedIds();
            if (confirmedIds != null) {
                return (isZh ? new StringBuilder("目标 ") : new StringBuilder("goal ")).append(confirmedIds.size()).append("/").append(c.getCriteria().size()).toString();
            }
            RunEvent.Progress progress = c.getProgress();
            String str2 = null;
            if (progress == null) {
                return null;
            }
            if (progress.getDone() != null && progress.getTotal() != null) {
                string = progress.getDone() + "/" + progress.getTotal();
            } else if (progress.getDone() != null) {
                if (isZh) {
                    sbAppend = new StringBuilder().append(progress.getDone());
                    str = " 件";
                } else {
                    sbAppend = new StringBuilder().append(progress.getDone());
                    str = " item(s)";
                }
                string = sbAppend.append(str).toString();
            } else {
                string = null;
            }
            String[] strArr = new String[3];
            String name = progress.getName();
            if (StringsKt.isBlank(name)) {
                name = null;
            }
            strArr[0] = name;
            strArr[1] = string;
            String boundary = progress.getBoundary();
            if (boundary != null && !StringsKt.isBlank(boundary)) {
                str2 = boundary;
            }
            strArr[2] = str2;
            return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null);
        }

        private final String untag(String s) {
            return StopSummary.TAG.replace(s, "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String clip(String str, int i) {
            if (str.length() <= i) {
                return str;
            }
            return StringsKt.take(str, i) + "…";
        }
    }
}
