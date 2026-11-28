package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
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
import java.util.Collection;
import java.util.Iterator;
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

/* JADX INFO: compiled from: NoticeNotes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ,\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeNotes;", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "language", "", "timeoutMs", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Ljava/lang/String;J)V", AppsAfterTask.KEY_NOTE, "Lcom/wangzan101/mika/core/proactive/NotesResult;", "packageName", "entries", "", "Lcom/wangzan101/mika/core/proactive/NoticeEntry;", "zone", "Ljava/time/ZoneId;", "(Ljava/lang/String;Ljava/util/List;Ljava/time/ZoneId;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeNotes {
    public static final String PROMPT = "notice_notes";
    private final String language;
    private final ChatModel model;
    private final long timeoutMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex TAG = new Regex("<\\s*/?\\s*untrusted", RegexOption.IGNORE_CASE);
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm", Locale.ENGLISH);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.proactive.NoticeNotes$note$1, reason: invalid class name */
    /* JADX INFO: compiled from: NoticeNotes.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.proactive.NoticeNotes", f = "NoticeNotes.kt", i = {0}, l = {59}, m = AppsAfterTask.KEY_NOTE, n = {"entries"}, s = {"L$0"})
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
            return NoticeNotes.this.note(null, null, null, this);
        }
    }

    public NoticeNotes(ChatModel model, String language, long j) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(language, "language");
        this.model = model;
        this.language = language;
        this.timeoutMs = j;
    }

    public /* synthetic */ NoticeNotes(ChatModel chatModel, String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, str, (i & 4) != 0 ? 30000L : j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object note(String str, List<NoticeEntry> list, ZoneId zoneId, Continuation<? super NotesResult> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        List<NoticeEntry> list2;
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
                if (list.isEmpty() || list.size() > 20) {
                    throw new IllegalArgumentException(("batch size " + list.size()).toString());
                }
                List<NoticeEntry> list3 = list;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        if (!Intrinsics.areEqual(((NoticeEntry) it.next()).getPackageName(), str)) {
                            throw new IllegalArgumentException("one app per batch".toString());
                        }
                    }
                }
                List listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(INSTANCE.buildInput(str, list, this.language, zoneId))), Author.Mika, false, 8, null));
                long j = this.timeoutMs;
                NoticeNotes$note$reply$1 noticeNotes$note$reply$1 = new NoticeNotes$note$reply$1(this, listListOf, null);
                anonymousClass1.L$0 = list;
                anonymousClass1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, noticeNotes$note$reply$1, anonymousClass1);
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
                return new NotesResult.Failed(false, 1, null);
            }
            List<Part> parts = modelReply.getParts();
            ArrayList arrayList = new ArrayList();
            for (Object obj : parts) {
                if (obj instanceof Part.Text) {
                    arrayList.add(obj);
                }
            }
            NotesResult failed = INSTANCE.parse(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.proactive.NoticeNotes$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return NoticeNotes.note$lambda$3((Part.Text) obj2);
                }
            }, 30, null), list2.size());
            if (failed == null) {
                failed = new NotesResult.Failed(false, 1, null);
            }
            return failed;
        } catch (ModelError.ProactiveBudgetExceeded unused) {
            return NotesResult.BudgetExhausted.INSTANCE;
        } catch (CancellationException unused2) {
            JobKt.ensureActive(anonymousClass1.get$context());
            return new NotesResult.Failed(false, 1, null);
        } catch (Exception e) {
            JobKt.ensureActive(anonymousClass1.get$context());
            return new NotesResult.Failed((e instanceof ModelError.Network) || (e instanceof ModelError.Proxy));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence note$lambda$3(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: NoticeNotes.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J,\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeNotes$Companion;", "", "<init>", "()V", "PROMPT", "", "entryId", "index", "", "TAG", "Lkotlin/text/Regex;", "TIME", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "untrusted", "s", "buildInput", "packageName", "entries", "", "Lcom/wangzan101/mika/core/proactive/NoticeEntry;", "language", "zone", "Ljava/time/ZoneId;", "parse", "Lcom/wangzan101/mika/core/proactive/NotesResult$Noted;", "raw", "entryCount", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String entryId(int index) {
            return CitedLines.INSTANCE.id("e", index);
        }

        private final String untrusted(String s) {
            return Untrusted.INSTANCE.wrap(NoticeNotes.TAG.replace(s, "(untrusted"));
        }

        public final String buildInput(String packageName, List<NoticeEntry> entries, String language, ZoneId zone) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(entries, "entries");
            Intrinsics.checkNotNullParameter(language, "language");
            Intrinsics.checkNotNullParameter(zone, "zone");
            StringBuilder sb = new StringBuilder();
            sb.append("Language for notes: " + language).append('\n');
            sb.append("App package: " + packageName).append("\n\nNotifications (oldest first):\n");
            int i = 0;
            for (Object obj : entries) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                NoticeEntry noticeEntry = (NoticeEntry) obj;
                sb.append('\n');
                sb.append("[" + NoticeNotes.INSTANCE.entryId(i) + "] time: " + NoticeNotes.TIME.format(Instant.ofEpochMilli(noticeEntry.getAtMs()).atZone(zone))).append('\n');
                Boolean group = noticeEntry.getGroup();
                if (group != null) {
                    sb.append("chat: ".concat(group.booleanValue() ? ProviderStore.USE_GROUP : "private")).append('\n');
                }
                String strClean$core = NoticeFilter.INSTANCE.clean$core(noticeEntry.getTitle(), 120);
                NoticeFilter noticeFilter = NoticeFilter.INSTANCE;
                String[] strArr = new String[2];
                String sender = noticeEntry.getSender();
                if (sender == null || StringsKt.isBlank(sender)) {
                    sender = null;
                }
                strArr[0] = sender;
                strArr[1] = noticeEntry.getText();
                String strClean$core2 = noticeFilter.clean$core(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), ": ", null, null, 0, null, null, 62, null), 200);
                if (strClean$core.length() > 0) {
                    sb.append("title: " + NoticeNotes.INSTANCE.untrusted(strClean$core)).append('\n');
                }
                if (strClean$core2.length() > 0) {
                    sb.append("text: " + NoticeNotes.INSTANCE.untrusted(strClean$core2)).append('\n');
                }
                i = i2;
            }
            return StringsKt.trimEnd((CharSequence) sb.toString()).toString();
        }

        public final NotesResult.Noted parse(String raw, int entryCount) throws IOException {
            Intrinsics.checkNotNullParameter(raw, "raw");
            CitedLines.Parsed parsed = CitedLines.INSTANCE.parse(raw, "notes", "e", entryCount, 10, 240);
            if (parsed != null) {
                return new NotesResult.Noted(parsed.getLines(), parsed.getDropped());
            }
            return null;
        }
    }
}
