package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.settings.ProviderStore;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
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

/* JADX INFO: compiled from: NoticeSpan.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ@\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013H\u0086@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeSpan;", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "language", "", "timeoutMs", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Ljava/lang/String;J)V", "digest", "Lcom/wangzan101/mika/core/proactive/DayResult;", "kind", "Lcom/wangzan101/mika/core/proactive/SpanKind;", RootControl.KEY_START, "input", "", "Lcom/wangzan101/mika/core/proactive/SpanInput;", "appLabel", "Lkotlin/Function1;", "(Lcom/wangzan101/mika/core/proactive/SpanKind;JLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeSpan {
    public static final String PROMPT_MONTH = "notice_month";
    public static final String PROMPT_WEEK = "notice_week";
    private final String language;
    private final ChatModel model;
    private final long timeoutMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex TAG = new Regex("<\\s*/?\\s*untrusted", RegexOption.IGNORE_CASE);
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd (EEE)", Locale.ENGLISH);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.proactive.NoticeSpan$digest$1, reason: invalid class name */
    /* JADX INFO: compiled from: NoticeSpan.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.proactive.NoticeSpan", f = "NoticeSpan.kt", i = {0}, l = {34}, m = "digest", n = {"input"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoticeSpan.this.digest(null, 0L, null, null, this);
        }
    }

    public NoticeSpan(ChatModel model, String language, long j) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(language, "language");
        this.model = model;
        this.language = language;
        this.timeoutMs = j;
    }

    public /* synthetic */ NoticeSpan(ChatModel chatModel, String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, str, (i & 4) != 0 ? 90000L : j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object digest(SpanKind spanKind, long j, List<SpanInput> list, Function1<? super String, String> function1, Continuation<? super DayResult> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        List<SpanInput> list2;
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
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                if (list.isEmpty()) {
                    throw new IllegalArgumentException("empty input".toString());
                }
                List listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(INSTANCE.buildInput(spanKind, j, list, this.language, function1))), Author.Mika, false, 8, null));
                long j2 = this.timeoutMs;
                NoticeSpan$digest$reply$1 noticeSpan$digest$reply$1 = new NoticeSpan$digest$reply$1(this, spanKind, listListOf, null);
                anonymousClass2.L$0 = list;
                anonymousClass2.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j2, noticeSpan$digest$reply$1, anonymousClass2);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list2 = list;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = (List) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            }
            ModelReply modelReply = (ModelReply) objWithTimeoutOrNull;
            if (modelReply == null) {
                return new DayResult.Failed(false, 1, null);
            }
            List<Part> parts = modelReply.getParts();
            ArrayList arrayList = new ArrayList();
            for (Object obj : parts) {
                if (obj instanceof Part.Text) {
                    arrayList.add(obj);
                }
            }
            DayResult failed = INSTANCE.parse(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.proactive.NoticeSpan$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return NoticeSpan.digest$lambda$1((Part.Text) obj2);
                }
            }, 30, null), list2.size());
            if (failed == null) {
                failed = new DayResult.Failed(false, 1, null);
            }
            return failed;
        } catch (ModelError.ProactiveBudgetExceeded unused) {
            return DayResult.BudgetExhausted.INSTANCE;
        } catch (CancellationException unused2) {
            JobKt.ensureActive(anonymousClass2.get$context());
            return new DayResult.Failed(false, 1, null);
        } catch (Exception e) {
            JobKt.ensureActive(anonymousClass2.get$context());
            return new DayResult.Failed((e instanceof ModelError.Network) || (e instanceof ModelError.Proxy));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence digest$lambda$1(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: NoticeSpan.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J@\u0010\u0017\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u00052\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001eJ\u0018\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeSpan$Companion;", "", "<init>", "()V", "PROMPT_WEEK", "", "PROMPT_MONTH", PageDialog.PROMPT, "kind", "Lcom/wangzan101/mika/core/proactive/SpanKind;", "lineId", "index", "", "TAG", "Lkotlin/text/Regex;", "DATE", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "untrusted", "s", "date", "day", "", "buildInput", RootControl.KEY_START, "input", "", "Lcom/wangzan101/mika/core/proactive/SpanInput;", "language", "appLabel", "Lkotlin/Function1;", "parse", "Lcom/wangzan101/mika/core/proactive/DayResult$Done;", "raw", "count", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String prompt(SpanKind kind) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            return kind == SpanKind.Week ? NoticeSpan.PROMPT_WEEK : NoticeSpan.PROMPT_MONTH;
        }

        public final String lineId(int index) {
            return CitedLines.INSTANCE.id("d", index);
        }

        private final String untrusted(String s) {
            return Untrusted.INSTANCE.wrap(NoticeSpan.TAG.replace(s, "(untrusted"));
        }

        private final String date(long day) {
            String str = NoticeSpan.DATE.format(LocalDate.ofEpochDay(day));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final String buildInput(SpanKind kind, long start, List<SpanInput> input, String language, Function1<? super String, String> appLabel) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(language, "language");
            Intrinsics.checkNotNullParameter(appLabel, "appLabel");
            StringBuilder sb = new StringBuilder();
            sb.append("Language for the digest: " + language).append('\n');
            if (kind == SpanKind.Week) {
                sb.append("Week: " + NoticeSpan.INSTANCE.date(start) + " to " + NoticeSpan.INSTANCE.date(start + ((long) 6))).append("\n\nLines from the daily digests of this week (oldest day first):\n");
            } else {
                sb.append("Month: " + DateTimeFormatter.ofPattern("yyyy-MM", Locale.ENGLISH).format(LocalDate.ofEpochDay(start))).append("\n\nLines from the weekly digests of this month (oldest week first):\n");
            }
            int i = 0;
            for (Object obj : input) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SpanInput spanInput = (SpanInput) obj;
                sb.append('\n');
                String string = (kind == SpanKind.Week ? new StringBuilder("date: ").append(NoticeSpan.INSTANCE.date(spanInput.getFrom())) : new StringBuilder("week: ").append(NoticeSpan.INSTANCE.date(spanInput.getFrom())).append(" to ").append(NoticeSpan.INSTANCE.date(spanInput.getFrom() + ((long) 6)))).toString();
                List<String> apps = spanInput.getLine().getApps();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(apps, 10));
                for (String str : apps) {
                    arrayList.add(NoticeFilter.INSTANCE.appName(appLabel.invoke(str), str));
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (((String) obj2).length() > 0) {
                        arrayList2.add(obj2);
                    }
                }
                List listDistinct = CollectionsKt.distinct(arrayList2);
                sb.append("[" + NoticeSpan.INSTANCE.lineId(i) + "] " + string + (listDistinct.isEmpty() ? "" : ", apps: " + CollectionsKt.joinToString$default(listDistinct, ", ", null, null, 0, null, null, 62, null))).append('\n');
                sb.append("line: " + NoticeSpan.INSTANCE.untrusted(NoticeFilter.INSTANCE.clean$core(spanInput.getLine().getText(), 300))).append('\n');
                i = i2;
            }
            return StringsKt.trimEnd((CharSequence) sb.toString()).toString();
        }

        public final DayResult.Done parse(String raw, int count) throws IOException {
            Intrinsics.checkNotNullParameter(raw, "raw");
            CitedLines.Parsed parsed = CitedLines.INSTANCE.parse(raw, "lines", "d", count, 20, 300);
            if (parsed != null) {
                return new DayResult.Done(parsed.getLines(), parsed.getDropped(), parsed.getBrief());
            }
            return null;
        }
    }
}
