package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.settings.ProviderStore;
import java.io.IOException;
import java.time.Instant;
import java.time.ZoneId;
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

/* JADX INFO: compiled from: NoticeDay.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ8\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0012H\u0086@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeDay;", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "language", "", "timeoutMs", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Ljava/lang/String;J)V", "digest", "Lcom/wangzan101/mika/core/proactive/DayResult;", "notes", "", "Lcom/wangzan101/mika/core/proactive/DigestNote;", "zone", "Ljava/time/ZoneId;", "appLabel", "Lkotlin/Function1;", "(Ljava/util/List;Ljava/time/ZoneId;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeDay {
    public static final String PROMPT = "notice_day";
    private final String language;
    private final ChatModel model;
    private final long timeoutMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex TAG = new Regex("<\\s*/?\\s*untrusted", RegexOption.IGNORE_CASE);
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm", Locale.ENGLISH);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.proactive.NoticeDay$digest$1, reason: invalid class name */
    /* JADX INFO: compiled from: NoticeDay.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.proactive.NoticeDay", f = "NoticeDay.kt", i = {0}, l = {39}, m = "digest", n = {"notes"}, s = {"L$0"})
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
            return NoticeDay.this.digest(null, null, null, this);
        }
    }

    public NoticeDay(ChatModel model, String language, long j) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(language, "language");
        this.model = model;
        this.language = language;
        this.timeoutMs = j;
    }

    public /* synthetic */ NoticeDay(ChatModel chatModel, String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, str, (i & 4) != 0 ? 30000L : j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object digest(List<DigestNote> list, ZoneId zoneId, Function1<? super String, String> function1, Continuation<? super DayResult> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        List<DigestNote> list2;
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
        Object objWithTimeoutOrNull = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                if (list.isEmpty() || list.size() > 60) {
                    throw new IllegalArgumentException(("notes " + list.size()).toString());
                }
                List listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(INSTANCE.buildInput(list, this.language, zoneId, function1))), Author.Mika, false, 8, null));
                long j = this.timeoutMs;
                NoticeDay$digest$reply$1 noticeDay$digest$reply$1 = new NoticeDay$digest$reply$1(this, listListOf, null);
                anonymousClass1.L$0 = list;
                anonymousClass1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, noticeDay$digest$reply$1, anonymousClass1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list2 = list;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = (List) anonymousClass1.L$0;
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
            DayResult failed = INSTANCE.parse(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.proactive.NoticeDay$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return NoticeDay.digest$lambda$1((Part.Text) obj2);
                }
            }, 30, null), list2.size());
            if (failed == null) {
                failed = new DayResult.Failed(false, 1, null);
            }
            return failed;
        } catch (ModelError.ProactiveBudgetExceeded unused) {
            return DayResult.BudgetExhausted.INSTANCE;
        } catch (CancellationException unused2) {
            JobKt.ensureActive(anonymousClass1.get$context());
            return new DayResult.Failed(false, 1, null);
        } catch (Exception e) {
            JobKt.ensureActive(anonymousClass1.get$context());
            return new DayResult.Failed((e instanceof ModelError.Network) || (e instanceof ModelError.Proxy));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence digest$lambda$1(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: NoticeDay.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J8\u0010\u0010\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0018J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeDay$Companion;", "", "<init>", "()V", "PROMPT", "", "noteId", "index", "", "TAG", "Lkotlin/text/Regex;", "TIME", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "untrusted", "s", "buildInput", "notes", "", "Lcom/wangzan101/mika/core/proactive/DigestNote;", "language", "zone", "Ljava/time/ZoneId;", "appLabel", "Lkotlin/Function1;", "parse", "Lcom/wangzan101/mika/core/proactive/DayResult$Done;", "raw", "noteCount", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String noteId(int index) {
            return CitedLines.INSTANCE.id("s", index);
        }

        private final String untrusted(String s) {
            return Untrusted.INSTANCE.wrap(NoticeDay.TAG.replace(s, "(untrusted"));
        }

        public final String buildInput(List<DigestNote> notes, String language, ZoneId zone, Function1<? super String, String> appLabel) {
            String strClean$core;
            Intrinsics.checkNotNullParameter(notes, "notes");
            Intrinsics.checkNotNullParameter(language, "language");
            Intrinsics.checkNotNullParameter(zone, "zone");
            Intrinsics.checkNotNullParameter(appLabel, "appLabel");
            StringBuilder sb = new StringBuilder();
            sb.append("Language for the digest: " + language).append("\n\nNotes from today (oldest first):\n");
            int i = 0;
            for (Object obj : notes) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DigestNote digestNote = (DigestNote) obj;
                sb.append('\n');
                String str = NoticeDay.TIME.format(Instant.ofEpochMilli(digestNote.getFromMs()).atZone(zone));
                String str2 = NoticeDay.TIME.format(Instant.ofEpochMilli(digestNote.getToMs()).atZone(zone));
                String strNoteId = NoticeDay.INSTANCE.noteId(i);
                String strAppName = NoticeFilter.INSTANCE.appName(appLabel.invoke(digestNote.getPackageName()), digestNote.getPackageName());
                if (!Intrinsics.areEqual(str, str2)) {
                    str = str + "-" + str2;
                }
                sb.append("[" + strNoteId + "] app: " + strAppName + ", time: " + str).append('\n');
                String title = digestNote.getTitle();
                if (title != null && (strClean$core = NoticeFilter.INSTANCE.clean$core(title, 40)) != null) {
                    if (strClean$core.length() <= 0) {
                        strClean$core = null;
                    }
                    if (strClean$core != null) {
                        sb.append("chat: " + NoticeDay.INSTANCE.untrusted(strClean$core)).append('\n');
                    }
                }
                sb.append("note: " + NoticeDay.INSTANCE.untrusted(NoticeFilter.INSTANCE.clean$core(digestNote.getText(), 240))).append('\n');
                i = i2;
            }
            return StringsKt.trimEnd((CharSequence) sb.toString()).toString();
        }

        public final DayResult.Done parse(String raw, int noteCount) throws IOException {
            Intrinsics.checkNotNullParameter(raw, "raw");
            CitedLines.Parsed parsed = CitedLines.INSTANCE.parse(raw, "lines", "s", noteCount, 15, 300);
            if (parsed != null) {
                return new DayResult.Done(parsed.getLines(), parsed.getDropped(), parsed.getBrief());
            }
            return null;
        }
    }
}
