package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.ModelJson;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.settings.ProviderStore;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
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
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: NoticeLearn.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011H\u0086@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeLearn;", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "language", "", "sensitiveAllowed", "", "contactsAllowed", "timeoutMs", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Ljava/lang/String;ZZJ)V", "learn", "Lcom/wangzan101/mika/core/proactive/LearnResult;", "packageName", "events", "", "Lcom/wangzan101/mika/core/proactive/LearnEvent;", "existing", "Lcom/wangzan101/mika/core/proactive/ExistingTopic;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeLearn {
    public static final String PROMPT = "notice_learn";
    private final boolean contactsAllowed;
    private final String language;
    private final ChatModel model;
    private final boolean sensitiveAllowed;
    private final long timeoutMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex TAG = new Regex("<\\s*/?\\s*untrusted", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.proactive.NoticeLearn$learn$1, reason: invalid class name */
    /* JADX INFO: compiled from: NoticeLearn.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.proactive.NoticeLearn", f = "NoticeLearn.kt", i = {0, 0}, l = {111}, m = "learn", n = {"events", "shown"}, s = {"L$0", "L$1"})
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
            return NoticeLearn.this.learn(null, null, null, this);
        }
    }

    public NoticeLearn(ChatModel model, String language, boolean z, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(language, "language");
        this.model = model;
        this.language = language;
        this.sensitiveAllowed = z;
        this.contactsAllowed = z2;
        this.timeoutMs = j;
    }

    public /* synthetic */ NoticeLearn(ChatModel chatModel, String str, boolean z, boolean z2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, str, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? 30000L : j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object learn(String str, List<LearnEvent> list, List<ExistingTopic> list2, Continuation<? super LearnResult> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        List<LearnEvent> list3;
        List<ExistingTopic> list4;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objWithTimeoutOrNull = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        boolean z = true;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                if (list.isEmpty() || list.size() > 12) {
                    throw new IllegalArgumentException(("batch size " + list.size()).toString());
                }
                List<LearnEvent> list5 = list;
                if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                    Iterator<T> it = list5.iterator();
                    while (it.hasNext()) {
                        if (!Intrinsics.areEqual(((LearnEvent) it.next()).getPackageName(), str)) {
                            throw new IllegalArgumentException("one app per batch".toString());
                        }
                    }
                }
                List<ExistingTopic> listTake = CollectionsKt.take(list2, 30);
                List listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(INSTANCE.buildInput(str, list, listTake, this.language, this.sensitiveAllowed, this.contactsAllowed))), Author.Mika, false, 8, null));
                long j = this.timeoutMs;
                NoticeLearn$learn$reply$1 noticeLearn$learn$reply$1 = new NoticeLearn$learn$reply$1(this, listListOf, null);
                anonymousClass2.L$0 = list;
                anonymousClass2.L$1 = listTake;
                anonymousClass2.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, noticeLearn$learn$reply$1, anonymousClass2);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list3 = list;
                list4 = listTake;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list4 = (List) anonymousClass2.L$1;
                list3 = (List) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            }
            ModelReply modelReply = (ModelReply) objWithTimeoutOrNull;
            if (modelReply == null) {
                return new LearnResult.Failed(false, false, 3, null);
            }
            List<Part> parts = modelReply.getParts();
            ArrayList arrayList = new ArrayList();
            for (Object obj : parts) {
                if (obj instanceof Part.Text) {
                    arrayList.add(obj);
                }
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.proactive.NoticeLearn$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return NoticeLearn.learn$lambda$3((Part.Text) obj2);
                }
            }, 30, null);
            Companion companion = INSTANCE;
            int size = list3.size();
            List<ExistingTopic> list6 = list4;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
            Iterator<T> it2 = list6.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ExistingTopic) it2.next()).getId());
            }
            LearnResult failed = companion.parse(strJoinToString$default, size, arrayList2, this.sensitiveAllowed, this.contactsAllowed);
            if (failed == null) {
                failed = new LearnResult.Failed(false, true, 1, null);
            }
            return failed;
        } catch (ModelError.ProactiveBudgetExceeded unused) {
            return LearnResult.BudgetExhausted.INSTANCE;
        } catch (CancellationException unused2) {
            JobKt.ensureActive(anonymousClass2.get$context());
            return new LearnResult.Failed(false, false, 3, null);
        } catch (Exception e) {
            JobKt.ensureActive(anonymousClass2.get$context());
            if (!(e instanceof ModelError.Network) && !(e instanceof ModelError.Proxy)) {
                z = false;
            }
            return new LearnResult.Failed(z, false, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence learn$lambda$3(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: NoticeLearn.kt */
    @Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001:\u00019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0002JF\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001aJ:\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001aJL\u0010!\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0$0\"2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00142\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u001a\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0005H\u0002J \u0010+\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020)2\u0006\u0010\u001f\u001a\u00020\bH\u0002J\u000e\u0010,\u001a\u00020-2\u0006\u0010\u001e\u001a\u00020\u0005J\u001f\u0010.\u001a\u0004\u0018\u00010\b2\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\bH\u0002¢\u0006\u0002\u00101J\u0018\u00102\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0005H\u0002J\u0019\u00103\u001a\u0004\u0018\u00010\u001a2\b\u00104\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0002\u00105J\u0010\u00106\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020)H\u0002J\u0010\u00107\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020)H\u0002J*\u00108\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u0014\u0018\u00010\"2\u0006\u0010\u001e\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeLearn$Companion;", "", "<init>", "()V", "PROMPT", "", "eventId", "index", "", "topicRef", "TAG", "Lkotlin/text/Regex;", "untrusted", "s", "outcomeWire", "o", "Lcom/wangzan101/mika/core/proactive/LearnOutcome;", "buildInput", "packageName", "events", "", "Lcom/wangzan101/mika/core/proactive/LearnEvent;", "existing", "Lcom/wangzan101/mika/core/proactive/ExistingTopic;", "language", "sensitiveAllowed", "", "contactsAllowed", "parse", "Lcom/wangzan101/mika/core/proactive/LearnResult$Learned;", "raw", "eventCount", "topicIds", "parseContacts", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/proactive/ContactSignal;", "", "Lcom/wangzan101/mika/core/proactive/ContactDrop;", "items", "Lkotlinx/serialization/json/JsonElement;", "wireOf", "Lkotlinx/serialization/json/JsonObject;", "name", "idsOf", "checkLabel", "Lcom/wangzan101/mika/core/proactive/NoticeLearn$Companion$LabelCheck;", "eventIndex", "id", "count", "(Ljava/lang/String;I)Ljava/lang/Integer;", "present", "flag", "e", "(Lkotlinx/serialization/json/JsonElement;)Ljava/lang/Boolean;", "signalShaped", "contactShaped", "itemsOf", "LabelCheck", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: NoticeLearn.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LearnOutcome.values().length];
                try {
                    iArr[LearnOutcome.Opened.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LearnOutcome.Dismissed.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LearnOutcome.None.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String eventId(int index) {
            return "n" + (index + 1);
        }

        public final String topicRef(int index) {
            return "t" + (index + 1);
        }

        private final String untrusted(String s) {
            return Untrusted.INSTANCE.wrap(NoticeLearn.TAG.replace(s, "(untrusted"));
        }

        private final String outcomeWire(LearnOutcome o) {
            int i = WhenMappings.$EnumSwitchMapping$0[o.ordinal()];
            if (i == 1) {
                return "opened";
            }
            if (i == 2) {
                return "dismissed";
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            return ProviderStore.USE_NONE;
        }

        public final String buildInput(String packageName, List<LearnEvent> events, List<ExistingTopic> existing, String language, boolean sensitiveAllowed, boolean contactsAllowed) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(events, "events");
            Intrinsics.checkNotNullParameter(existing, "existing");
            Intrinsics.checkNotNullParameter(language, "language");
            StringBuilder sb = new StringBuilder();
            sb.append("Language for labels: " + language).append('\n');
            sb.append("App package: " + packageName).append('\n');
            sb.append("Sensitive topics: ".concat(sensitiveAllowed ? "allowed" : "not allowed")).append('\n');
            sb.append("Contacts: ".concat(contactsAllowed ? "on" : "off")).append("\n\n");
            int i = 0;
            if (existing.isEmpty()) {
                sb.append("Existing topics: none\n");
            } else {
                sb.append("Existing topics (cite one of these ids when it is about the same subject):\n");
                int i2 = 0;
                for (Object obj : existing) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    ExistingTopic existingTopic = (ExistingTopic) obj;
                    sb.append("[" + NoticeLearn.INSTANCE.topicRef(i2) + "] kind: " + existingTopic.getKind().getWire() + ", label: " + NoticeLearn.INSTANCE.untrusted(NoticeFilter.INSTANCE.clean$core(existingTopic.getLabel(), 24))).append('\n');
                    i2 = i3;
                }
            }
            sb.append("\nNotifications (oldest first):\n");
            for (Object obj2 : events) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                LearnEvent learnEvent = (LearnEvent) obj2;
                sb.append('\n');
                sb.append("[" + NoticeLearn.INSTANCE.eventId(i) + "] user action: " + NoticeLearn.INSTANCE.outcomeWire(learnEvent.getOutcome())).append('\n');
                Boolean group = learnEvent.getGroup();
                if (group != null) {
                    sb.append("chat: ".concat(group.booleanValue() ? ProviderStore.USE_GROUP : "private")).append('\n');
                }
                String strClean$core = NoticeFilter.INSTANCE.clean$core(learnEvent.getTitle(), 120);
                String strClean$core2 = NoticeFilter.INSTANCE.clean$core(learnEvent.getText(), 200);
                if (strClean$core.length() > 0) {
                    sb.append("title: " + NoticeLearn.INSTANCE.untrusted(strClean$core)).append('\n');
                }
                if (strClean$core2.length() > 0) {
                    sb.append("text: " + NoticeLearn.INSTANCE.untrusted(strClean$core2)).append('\n');
                }
                i = i4;
            }
            return StringsKt.trimEnd((CharSequence) sb.toString()).toString();
        }

        /* JADX WARN: Code duplicated, block: B:106:0x01e4  */
        /* JADX WARN: Code duplicated, block: B:134:0x025c  */
        /* JADX WARN: Code duplicated, block: B:73:0x0131  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final LearnResult.Learned parse(String raw, int eventCount, List<String> topicIds, boolean sensitiveAllowed, boolean contactsAllowed) throws IOException {
            Iterator it;
            String lowerCase;
            String content;
            String content2;
            String string;
            String string2;
            Integer next;
            String content3;
            List<String> topicIds2 = topicIds;
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(topicIds2, "topicIds");
            Pair<List<JsonElement>, List<JsonElement>> pairItemsOf = itemsOf(raw);
            LearnResult.Learned learned = null;
            if (pairItemsOf == null) {
                return null;
            }
            List<JsonElement> listComponent1 = pairItemsOf.component1();
            List<JsonElement> listComponent2 = pairItemsOf.component2();
            List<JsonElement> list = listComponent1;
            if (!list.isEmpty() || !listComponent2.isEmpty()) {
                List listPlus = CollectionsKt.plus((Collection) list, (Iterable) listComponent2);
                if (!(listPlus instanceof Collection) || !listPlus.isEmpty()) {
                    Iterator it2 = listPlus.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((JsonElement) it2.next()) instanceof JsonObject) {
                                break;
                            }
                            topicIds2 = topicIds;
                            learned = null;
                        }
                    }
                }
                return learned;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            Iterator it3 = listComponent1.iterator();
            int i = 0;
            while (it3.hasNext()) {
                Object next2 = it3.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JsonElement jsonElement = (JsonElement) next2;
                if (i >= 8) {
                    parse$drop(linkedHashMap, LearnDrop.OverLimit);
                } else {
                    JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : learned;
                    if (jsonObject == 0) {
                        parse$drop(linkedHashMap, LearnDrop.Malformed);
                    } else {
                        if (NoticeLearn.INSTANCE.present(jsonObject, "type") || NoticeLearn.INSTANCE.present(jsonObject, "relation")) {
                            it = it3;
                            parse$drop(linkedHashMap, LearnDrop.Malformed);
                        } else {
                            List<Integer> listIdsOf = NoticeLearn.INSTANCE.idsOf(jsonObject, eventCount);
                            if (listIdsOf == null) {
                                parse$drop(linkedHashMap, LearnDrop.UnknownId);
                            } else if (listIdsOf.isEmpty()) {
                                parse$drop(linkedHashMap, LearnDrop.NoIds);
                            } else {
                                JsonElement jsonElementField = ModelJson.INSTANCE.field(jsonObject, "topic");
                                JsonElement jsonElementField2 = ModelJson.INSTANCE.field(jsonObject, "new");
                                boolean z = (jsonElementField == null || (jsonElementField instanceof JsonNull)) ? false : true;
                                if (z == ((jsonElementField2 == null || (jsonElementField2 instanceof JsonNull)) ? false : true)) {
                                    parse$drop(linkedHashMap, LearnDrop.Malformed);
                                } else if (z) {
                                    JsonPrimitive jsonPrimitive = jsonElementField instanceof JsonPrimitive ? (JsonPrimitive) jsonElementField : null;
                                    if (jsonPrimitive == null) {
                                        string2 = null;
                                    } else {
                                        if (!jsonPrimitive.getIsString()) {
                                            jsonPrimitive = null;
                                        }
                                        if (jsonPrimitive == null || (content3 = jsonPrimitive.getContent()) == null) {
                                            string2 = null;
                                        } else {
                                            string2 = StringsKt.trim((CharSequence) content3).toString();
                                        }
                                    }
                                    Iterator<Integer> it4 = CollectionsKt.getIndices(topicIds2).iterator();
                                    do {
                                        if (!it4.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it4.next();
                                    } while (!Intrinsics.areEqual(NoticeLearn.INSTANCE.topicRef(next.intValue()), string2));
                                    Integer num = next;
                                    if (num == null) {
                                        parse$drop(linkedHashMap, LearnDrop.UnknownTopic);
                                    } else {
                                        arrayList.add(new LearnSignal(listIdsOf, topicIds2.get(num.intValue()), null, null, false, 28, null));
                                    }
                                } else {
                                    JsonObject jsonObject2 = jsonElementField2 instanceof JsonObject ? (JsonObject) jsonElementField2 : null;
                                    if (jsonObject2 == null) {
                                        parse$drop(linkedHashMap, LearnDrop.Malformed);
                                    } else {
                                        TopicKind.Companion companion = TopicKind.INSTANCE;
                                        JsonElement jsonElementField3 = ModelJson.INSTANCE.field(jsonObject2, "kind");
                                        JsonPrimitive jsonPrimitive2 = jsonElementField3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElementField3 : null;
                                        if (jsonPrimitive2 == null) {
                                            lowerCase = null;
                                        } else {
                                            if (!Boolean.valueOf(jsonPrimitive2.getIsString()).booleanValue()) {
                                                jsonPrimitive2 = null;
                                            }
                                            if (jsonPrimitive2 == null || (content2 = jsonPrimitive2.getContent()) == null || (string = StringsKt.trim((CharSequence) content2).toString()) == null) {
                                                lowerCase = null;
                                            } else {
                                                lowerCase = string.toLowerCase(Locale.ROOT);
                                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                            }
                                        }
                                        TopicKind topicKindOfWire = companion.ofWire(lowerCase);
                                        if (topicKindOfWire == null) {
                                            parse$drop(linkedHashMap, LearnDrop.BadKind);
                                        } else {
                                            Boolean boolFlag = NoticeLearn.INSTANCE.flag(ModelJson.INSTANCE.field(jsonObject2, "sensitive"));
                                            if (boolFlag == null) {
                                                it = it3;
                                                parse$drop(linkedHashMap, LearnDrop.Malformed);
                                            } else {
                                                boolean zBooleanValue = boolFlag.booleanValue();
                                                it = it3;
                                                Boolean boolFlag2 = NoticeLearn.INSTANCE.flag(ModelJson.INSTANCE.field(jsonObject, "sensitive"));
                                                if (boolFlag2 != null) {
                                                    boolean z2 = zBooleanValue || boolFlag2.booleanValue();
                                                    if (z2 && !sensitiveAllowed) {
                                                        parse$drop(linkedHashMap, LearnDrop.SensitiveOff);
                                                    } else {
                                                        JsonElement jsonElementField4 = ModelJson.INSTANCE.field(jsonObject2, "label");
                                                        JsonPrimitive jsonPrimitive3 = jsonElementField4 instanceof JsonPrimitive ? (JsonPrimitive) jsonElementField4 : null;
                                                        if (jsonPrimitive3 == null) {
                                                            content = null;
                                                        } else {
                                                            if (!jsonPrimitive3.getIsString()) {
                                                                jsonPrimitive3 = null;
                                                            }
                                                            if (jsonPrimitive3 != null) {
                                                                content = jsonPrimitive3.getContent();
                                                            } else {
                                                                content = null;
                                                            }
                                                        }
                                                        if (content == null) {
                                                            content = "";
                                                        }
                                                        LabelCheck labelCheckCheckLabel = NoticeLearn.INSTANCE.checkLabel(content);
                                                        if (labelCheckCheckLabel instanceof LabelCheck.Ok) {
                                                            arrayList.add(new LearnSignal(listIdsOf, null, topicKindOfWire, ((LabelCheck.Ok) labelCheckCheckLabel).getLabel(), z2, 2, null));
                                                        } else {
                                                            if (!(labelCheckCheckLabel instanceof LabelCheck.Bad)) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            parse$drop(linkedHashMap, ((LabelCheck.Bad) labelCheckCheckLabel).getWhy());
                                                        }
                                                    }
                                                } else {
                                                    parse$drop(linkedHashMap, LearnDrop.Malformed);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        topicIds2 = topicIds;
                        i = i2;
                        it3 = it;
                        learned = null;
                    }
                }
                it = it3;
                topicIds2 = topicIds;
                i = i2;
                it3 = it;
                learned = null;
            }
            Pair<List<ContactSignal>, Map<ContactDrop, Integer>> contacts = parseContacts(listComponent2, eventCount, sensitiveAllowed, contactsAllowed);
            return new LearnResult.Learned(arrayList, linkedHashMap, contacts.component1(), contacts.component2());
        }

        private static final void parse$drop(LinkedHashMap<LearnDrop, Integer> linkedHashMap, LearnDrop learnDrop) {
            LinkedHashMap<LearnDrop, Integer> linkedHashMap2 = linkedHashMap;
            Integer num = linkedHashMap.get(learnDrop);
            linkedHashMap2.put(learnDrop, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }

        private final Pair<List<ContactSignal>, Map<ContactDrop, Integer>> parseContacts(List<? extends JsonElement> items, int eventCount, boolean sensitiveAllowed, boolean contactsAllowed) throws IOException {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (contactsAllowed) {
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (Object obj : items) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    JsonElement jsonElement = (JsonElement) obj;
                    if (i >= 6) {
                        parseContacts$drop$10(linkedHashMap, ContactDrop.OverLimit);
                    } else {
                        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                        if (jsonObject == null) {
                            parseContacts$drop$10(linkedHashMap, ContactDrop.Malformed);
                        } else {
                            List<Integer> listIdsOf = NoticeLearn.INSTANCE.idsOf(jsonObject, eventCount);
                            if (listIdsOf == null) {
                                parseContacts$drop$10(linkedHashMap, ContactDrop.UnknownId);
                            } else if (listIdsOf.isEmpty()) {
                                parseContacts$drop$10(linkedHashMap, ContactDrop.NoIds);
                            } else {
                                ContactType contactTypeOfWire = ContactType.INSTANCE.ofWire(NoticeLearn.INSTANCE.wireOf(jsonObject, "type"));
                                if (contactTypeOfWire == null) {
                                    parseContacts$drop$10(linkedHashMap, ContactDrop.Malformed);
                                } else {
                                    ContactRelation contactRelationOfWire = ContactRelation.INSTANCE.ofWire(NoticeLearn.INSTANCE.wireOf(jsonObject, "relation"));
                                    if (contactRelationOfWire == null) {
                                        contactRelationOfWire = ContactRelation.Unknown;
                                    }
                                    if (contactRelationOfWire == ContactRelation.Partner && !sensitiveAllowed) {
                                        contactRelationOfWire = ContactRelation.Unknown;
                                    }
                                    arrayList.add(new ContactSignal(listIdsOf, contactTypeOfWire, contactRelationOfWire));
                                }
                            }
                        }
                    }
                    i = i2;
                }
                return TuplesKt.to(arrayList, linkedHashMap);
            }
            for (JsonElement jsonElement2 : items) {
                parseContacts$drop$10(linkedHashMap, ContactDrop.Off);
            }
            return TuplesKt.to(CollectionsKt.emptyList(), linkedHashMap);
        }

        private static final void parseContacts$drop$10(LinkedHashMap<ContactDrop, Integer> linkedHashMap, ContactDrop contactDrop) {
            LinkedHashMap<ContactDrop, Integer> linkedHashMap2 = linkedHashMap;
            Integer num = linkedHashMap.get(contactDrop);
            linkedHashMap2.put(contactDrop, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }

        private final String wireOf(JsonObject o, String name) throws IOException {
            String content;
            String string;
            JsonElement jsonElementField = ModelJson.INSTANCE.field(o, name);
            JsonPrimitive jsonPrimitive = jsonElementField instanceof JsonPrimitive ? (JsonPrimitive) jsonElementField : null;
            if (jsonPrimitive == null) {
                return null;
            }
            if (!jsonPrimitive.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || (string = StringsKt.trim((CharSequence) content).toString()) == null) {
                return null;
            }
            String lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x006b  */
        private final List<Integer> idsOf(JsonObject o, int eventCount) throws IOException {
            Integer numEventIndex;
            String content;
            String string;
            JsonElement jsonElementField = ModelJson.INSTANCE.field(o, "ids");
            JsonArray jsonArrayEmptyList = jsonElementField instanceof JsonArray ? (JsonArray) jsonElementField : null;
            if (jsonArrayEmptyList == null) {
                jsonArrayEmptyList = CollectionsKt.emptyList();
            }
            Iterable<JsonElement> iterable = jsonArrayEmptyList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            for (JsonElement jsonElement : iterable) {
                JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                if (jsonPrimitive == null) {
                    numEventIndex = null;
                } else {
                    if (!jsonPrimitive.getIsString()) {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || (string = StringsKt.trim((CharSequence) content).toString()) == null) {
                        numEventIndex = null;
                    } else {
                        numEventIndex = NoticeLearn.INSTANCE.eventIndex(string, eventCount);
                    }
                }
                arrayList.add(numEventIndex);
            }
            ArrayList arrayList2 = arrayList;
            if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        return null;
                    }
                }
            }
            return CollectionsKt.distinct(CollectionsKt.filterNotNull(arrayList2));
        }

        /* JADX INFO: compiled from: NoticeLearn.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeLearn$Companion$LabelCheck;", "", "Ok", "Bad", "Lcom/wangzan101/mika/core/proactive/NoticeLearn$Companion$LabelCheck$Bad;", "Lcom/wangzan101/mika/core/proactive/NoticeLearn$Companion$LabelCheck$Ok;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public interface LabelCheck {

            /* JADX INFO: compiled from: NoticeLearn.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeLearn$Companion$LabelCheck$Ok;", "Lcom/wangzan101/mika/core/proactive/NoticeLearn$Companion$LabelCheck;", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class Ok implements LabelCheck {
                private final String label;

                public static /* synthetic */ Ok copy$default(Ok ok, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = ok.label;
                    }
                    return ok.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getLabel() {
                    return this.label;
                }

                public final Ok copy(String label) {
                    Intrinsics.checkNotNullParameter(label, "label");
                    return new Ok(label);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Ok) && Intrinsics.areEqual(this.label, ((Ok) other).label);
                }

                public int hashCode() {
                    return this.label.hashCode();
                }

                public String toString() {
                    return "Ok(label=" + this.label + ")";
                }

                public Ok(String label) {
                    Intrinsics.checkNotNullParameter(label, "label");
                    this.label = label;
                }

                public final String getLabel() {
                    return this.label;
                }
            }

            /* JADX INFO: compiled from: NoticeLearn.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeLearn$Companion$LabelCheck$Bad;", "Lcom/wangzan101/mika/core/proactive/NoticeLearn$Companion$LabelCheck;", "why", "Lcom/wangzan101/mika/core/proactive/LearnDrop;", "<init>", "(Lcom/wangzan101/mika/core/proactive/LearnDrop;)V", "getWhy", "()Lcom/wangzan101/mika/core/proactive/LearnDrop;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class Bad implements LabelCheck {
                private final LearnDrop why;

                public static /* synthetic */ Bad copy$default(Bad bad, LearnDrop learnDrop, int i, Object obj) {
                    if ((i & 1) != 0) {
                        learnDrop = bad.why;
                    }
                    return bad.copy(learnDrop);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final LearnDrop getWhy() {
                    return this.why;
                }

                public final Bad copy(LearnDrop why) {
                    Intrinsics.checkNotNullParameter(why, "why");
                    return new Bad(why);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Bad) && this.why == ((Bad) other).why;
                }

                public int hashCode() {
                    return this.why.hashCode();
                }

                public String toString() {
                    return "Bad(why=" + this.why + ")";
                }

                public Bad(LearnDrop why) {
                    Intrinsics.checkNotNullParameter(why, "why");
                    this.why = why;
                }

                public final LearnDrop getWhy() {
                    return this.why;
                }
            }
        }

        public final LabelCheck checkLabel(String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            String strClean$core = NoticeFilter.INSTANCE.clean$core(raw, 1000);
            if (strClean$core.length() == 0) {
                return new LabelCheck.Bad(LearnDrop.BadLabel);
            }
            String strNfkc = LearnText.INSTANCE.nfkc(strClean$core);
            if (LearnText.INSTANCE.urlLike(strNfkc)) {
                return new LabelCheck.Bad(LearnDrop.UrlLike);
            }
            if (LearnText.INSTANCE.longDigits(strNfkc)) {
                return new LabelCheck.Bad(LearnDrop.LongDigits);
            }
            if (LearnText.INSTANCE.sensitive(strClean$core)) {
                return new LabelCheck.Bad(LearnDrop.Sensitive);
            }
            String string = StringsKt.trim((CharSequence) NoticeFilter.INSTANCE.cap$core(strClean$core, 24)).toString();
            return string.length() == 0 ? new LabelCheck.Bad(LearnDrop.BadLabel) : new LabelCheck.Ok(string);
        }

        private final Integer eventIndex(String id, int count) {
            if (!StringsKt.startsWith$default(id, "n", false, 2, (Object) null)) {
                return null;
            }
            String strSubstring = id.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Integer intOrNull = StringsKt.toIntOrNull(strSubstring);
            if (intOrNull == null) {
                return null;
            }
            Integer numValueOf = Integer.valueOf(intOrNull.intValue() - 1);
            int iIntValue = numValueOf.intValue();
            if (iIntValue < 0 || iIntValue >= count || !Intrinsics.areEqual(NoticeLearn.INSTANCE.eventId(iIntValue), id)) {
                return null;
            }
            return numValueOf;
        }

        private final boolean present(JsonObject o, String name) throws IOException {
            JsonElement jsonElementField = ModelJson.INSTANCE.field(o, name);
            return (jsonElementField == null || (jsonElementField instanceof JsonNull)) ? false : true;
        }

        private final Boolean flag(JsonElement e) {
            if (e == null || (e instanceof JsonNull)) {
                return false;
            }
            if (e instanceof JsonPrimitive) {
                String lowerCase = StringsKt.trim((CharSequence) ((JsonPrimitive) e).getContent()).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, "true")) {
                    return true;
                }
                if (Intrinsics.areEqual(lowerCase, "false")) {
                    return false;
                }
            }
            return null;
        }

        private final boolean signalShaped(JsonObject o) {
            return present(o, "topic") || present(o, "new");
        }

        private final boolean contactShaped(JsonObject o) {
            return !signalShaped(o) && (present(o, "type") || present(o, "relation"));
        }

        private final Pair<List<JsonElement>, List<JsonElement>> itemsOf(String raw) throws IOException {
            Pair pair;
            if (raw.length() > 32000) {
                return null;
            }
            ReplyJson.Ending ending = ReplyJson.INSTANCE.ending(ReplyJson.INSTANCE.normalise(raw));
            if (!(ending instanceof ReplyJson.Ending.Value)) {
                if (Intrinsics.areEqual(ending, ReplyJson.Ending.GaveUp.INSTANCE) || Intrinsics.areEqual(ending, ReplyJson.Ending.None.INSTANCE)) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            Object element = ((ReplyJson.Ending.Value) ending).getElement();
            if (element instanceof JsonArray) {
                Iterable iterable = (Iterable) element;
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    JsonElement jsonElement = (JsonElement) obj;
                    if (!(jsonElement instanceof JsonObject) || !NoticeLearn.INSTANCE.contactShaped((JsonObject) jsonElement)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : iterable) {
                    JsonElement jsonElement2 = (JsonElement) obj2;
                    if ((jsonElement2 instanceof JsonObject) && NoticeLearn.INSTANCE.contactShaped((JsonObject) jsonElement2)) {
                        arrayList3.add(obj2);
                    }
                }
                pair = TuplesKt.to(arrayList2, arrayList3);
            } else {
                if (!(element instanceof JsonObject)) {
                    return null;
                }
                JsonObject jsonObject = (JsonObject) element;
                JsonElement jsonElementField = ModelJson.INSTANCE.field(jsonObject, "signals");
                JsonArray jsonArray = jsonElementField instanceof JsonArray ? (JsonArray) jsonElementField : null;
                JsonElement jsonElementField2 = ModelJson.INSTANCE.field(jsonObject, "contacts");
                JsonArray jsonArray2 = jsonElementField2 instanceof JsonArray ? (JsonArray) jsonElementField2 : null;
                if (jsonArray == null && jsonArray2 == null) {
                    return null;
                }
                JsonArray jsonArrayEmptyList = jsonArray;
                if (jsonArrayEmptyList == null) {
                    jsonArrayEmptyList = CollectionsKt.emptyList();
                }
                List list = CollectionsKt.toList(jsonArrayEmptyList);
                JsonArray jsonArrayEmptyList2 = jsonArray2;
                if (jsonArrayEmptyList2 == null) {
                    jsonArrayEmptyList2 = CollectionsKt.emptyList();
                }
                pair = TuplesKt.to(list, CollectionsKt.toList(jsonArrayEmptyList2));
            }
            List list2 = (List) pair.component1();
            List list3 = (List) pair.component2();
            List list4 = list2;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : list4) {
                JsonElement jsonElement3 = (JsonElement) obj3;
                if (!(jsonElement3 instanceof JsonObject) || !NoticeLearn.INSTANCE.contactShaped((JsonObject) jsonElement3)) {
                    arrayList4.add(obj3);
                }
            }
            ArrayList arrayList5 = arrayList4;
            List list5 = list3;
            ArrayList arrayList6 = new ArrayList();
            for (Object obj4 : list5) {
                JsonElement jsonElement4 = (JsonElement) obj4;
                if ((jsonElement4 instanceof JsonObject) && NoticeLearn.INSTANCE.signalShaped((JsonObject) jsonElement4)) {
                    arrayList6.add(obj4);
                }
            }
            List listPlus = CollectionsKt.plus((Collection) arrayList5, (Iterable) arrayList6);
            ArrayList arrayList7 = new ArrayList();
            for (Object obj5 : list5) {
                JsonElement jsonElement5 = (JsonElement) obj5;
                if (!(jsonElement5 instanceof JsonObject) || !NoticeLearn.INSTANCE.signalShaped((JsonObject) jsonElement5)) {
                    arrayList7.add(obj5);
                }
            }
            ArrayList arrayList8 = arrayList7;
            ArrayList arrayList9 = new ArrayList();
            for (Object obj6 : list4) {
                JsonElement jsonElement6 = (JsonElement) obj6;
                if ((jsonElement6 instanceof JsonObject) && NoticeLearn.INSTANCE.contactShaped((JsonObject) jsonElement6)) {
                    arrayList9.add(obj6);
                }
            }
            return TuplesKt.to(listPlus, CollectionsKt.plus((Collection) arrayList8, (Iterable) arrayList9));
        }
    }
}
