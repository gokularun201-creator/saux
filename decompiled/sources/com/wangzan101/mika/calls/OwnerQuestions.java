package com.wangzan101.mika.calls;

import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: OwnerQuestions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0002$%B\u0093\u0001\u00126\u0010\u0002\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003\u00126\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0004\b\u0012\u0010\u0013J4\u0010\u0014\u001a\u00020\u00182\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u001aJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u0004J\u0016\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004J\u0016\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004J\u000e\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0004J\u000e\u0010 \u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0004J\u0018\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0004H\u0002R>\u0010\u0002\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00160\u0015j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/calls/OwnerQuestions;", "", "write", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", TerminalActivity.EXTRA_CONVERSATION, "Lcom/wangzan101/mika/core/agent/Turn;", "turn", "", "askedLine", "question", "", "notified", "answeredLine", "Lkotlin/Function0;", "withdrawnLine", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", AbstractCircuitBreaker.PROPERTY_NAME, "Ljava/util/LinkedHashMap;", "Lcom/wangzan101/mika/calls/OwnerQuestions$Entry;", "Lkotlin/collections/LinkedHashMap;", "Lcom/wangzan101/mika/calls/OwnerQuestions$Handle;", "onAnswer", "Lkotlin/Function1;", HelperHandoff.KEY_TOKEN, TaskService.EXTRA_ANSWER, "text", "answerIn", "cancel", "withdraw", "deliver", "entry", TaskService.KEY_REPLY, "Handle", "Entry", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OwnerQuestions {
    public static final int $stable = 8;
    private final Function0<String> answeredLine;
    private final Function2<String, Boolean, String> askedLine;
    private final LinkedHashMap<String, Entry> open;
    private final Function0<String> withdrawnLine;
    private final Function2<String, Turn, Unit> write;

    /* JADX WARN: Multi-variable type inference failed */
    public OwnerQuestions(Function2<? super String, ? super Turn, Unit> write, Function2<? super String, ? super Boolean, String> askedLine, Function0<String> answeredLine, Function0<String> withdrawnLine) {
        Intrinsics.checkNotNullParameter(write, "write");
        Intrinsics.checkNotNullParameter(askedLine, "askedLine");
        Intrinsics.checkNotNullParameter(answeredLine, "answeredLine");
        Intrinsics.checkNotNullParameter(withdrawnLine, "withdrawnLine");
        this.write = write;
        this.askedLine = askedLine;
        this.answeredLine = answeredLine;
        this.withdrawnLine = withdrawnLine;
        this.open = new LinkedHashMap<>();
    }

    /* JADX INFO: compiled from: OwnerQuestions.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/OwnerQuestions$Handle;", "", HelperHandoff.KEY_TOKEN, "", TerminalActivity.EXTRA_CONVERSATION, "question", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "getConversationId", "getQuestion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Handle {
        public static final int $stable = 0;
        private final String conversationId;
        private final String question;
        private final String token;

        public Handle(String token, String str, String question) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(question, "question");
            this.token = token;
            this.conversationId = str;
            this.question = question;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final String getQuestion() {
            return this.question;
        }

        public final String getToken() {
            return this.token;
        }
    }

    /* JADX INFO: compiled from: OwnerQuestions.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/calls/OwnerQuestions$Entry;", "", "handle", "Lcom/wangzan101/mika/calls/OwnerQuestions$Handle;", "onAnswer", "Lkotlin/Function1;", "", "", "<init>", "(Lcom/wangzan101/mika/calls/OwnerQuestions$Handle;Lkotlin/jvm/functions/Function1;)V", "getHandle", "()Lcom/wangzan101/mika/calls/OwnerQuestions$Handle;", "getOnAnswer", "()Lkotlin/jvm/functions/Function1;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Entry {
        private final Handle handle;
        private final Function1<String, Unit> onAnswer;

        /* JADX WARN: Multi-variable type inference failed */
        public Entry(Handle handle, Function1<? super String, Unit> onAnswer) {
            Intrinsics.checkNotNullParameter(handle, "handle");
            Intrinsics.checkNotNullParameter(onAnswer, "onAnswer");
            this.handle = handle;
            this.onAnswer = onAnswer;
        }

        public final Handle getHandle() {
            return this.handle;
        }

        public final Function1<String, Unit> getOnAnswer() {
            return this.onAnswer;
        }
    }

    public final Handle open(String conversationId, String question, boolean notified, Function1<? super String, Unit> onAnswer) {
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(onAnswer, "onAnswer");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Handle handle = new Handle(string, conversationId, question);
        synchronized (this.open) {
            this.open.put(handle.getToken(), new Entry(handle, onAnswer));
            Unit unit = Unit.INSTANCE;
        }
        if (conversationId != null) {
            this.write.invoke(conversationId, new Turn("", this.askedLine.invoke(question, Boolean.valueOf(notified)), "desk_report", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777208, null));
        }
        return handle;
    }

    public final String question(String token) {
        String question;
        Handle handle;
        Intrinsics.checkNotNullParameter(token, "token");
        synchronized (this.open) {
            Entry entry = this.open.get(token);
            question = (entry == null || (handle = entry.getHandle()) == null) ? null : handle.getQuestion();
        }
        return question;
    }

    public final boolean answer(String token, String text) {
        Entry entryRemove;
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(text, "text");
        String string = StringsKt.trim((CharSequence) text).toString();
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return false;
        }
        synchronized (this.open) {
            entryRemove = this.open.remove(token);
        }
        if (entryRemove == null) {
            return false;
        }
        deliver(entryRemove, string);
        return true;
    }

    public final boolean answerIn(String conversationId, String text) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(text, "text");
        String string = StringsKt.trim((CharSequence) text).toString();
        Entry entry = null;
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return false;
        }
        synchronized (this.open) {
            Collection<Entry> collectionValues = this.open.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Object obj = null;
            for (Object obj2 : collectionValues) {
                if (Intrinsics.areEqual(((Entry) obj2).getHandle().getConversationId(), conversationId)) {
                    obj = obj2;
                }
            }
            Entry entry2 = (Entry) obj;
            if (entry2 != null) {
                this.open.remove(entry2.getHandle().getToken());
                entry = entry2;
            }
        }
        if (entry == null) {
            return false;
        }
        deliver(entry, string);
        return true;
    }

    public final void cancel(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        synchronized (this.open) {
            this.open.remove(token);
        }
    }

    public final void withdraw(String token) {
        Entry entryRemove;
        String conversationId;
        Intrinsics.checkNotNullParameter(token, "token");
        synchronized (this.open) {
            entryRemove = this.open.remove(token);
        }
        if (entryRemove == null || (conversationId = entryRemove.getHandle().getConversationId()) == null) {
            return;
        }
        this.write.invoke(conversationId, new Turn("", this.withdrawnLine.invoke(), "desk_report", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777208, null));
    }

    private final void deliver(Entry entry, String reply) {
        String conversationId = entry.getHandle().getConversationId();
        if (conversationId != null) {
            this.write.invoke(conversationId, new Turn(reply, this.answeredLine.invoke(), "desk_report", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777208, null));
        }
        entry.getOnAnswer().invoke(reply);
    }
}
