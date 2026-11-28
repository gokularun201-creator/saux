package com.wangzan101.mika.task;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.core.trigger.ConditionNotify;
import com.wangzan101.mika.core.trigger.TriggerDefinition;
import com.wangzan101.mika.core.trigger.TriggerSource;
import com.wangzan101.mika.settings.FeatureFlags;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ExternalSchedule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/task/ExternalSchedule;", "", "<init>", "()V", "ACTION", "", "LIMIT_PER_MINUTE", "", "WINDOW_MS", "", "PREFS", "KEY_RECENT", "MAX_PROMPT", "accept", "Lcom/wangzan101/mika/task/ExternalSchedule$Outcome;", "context", "Landroid/content/Context;", PageDialog.PROMPT, MainScreenWatch.KEY_AT, "allowNow", "", "prefs", "Landroid/content/SharedPreferences;", "Outcome", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExternalSchedule {
    public static final int $stable = 0;
    public static final String ACTION = "com.arvindvincentz.saux.SCHEDULE";
    public static final ExternalSchedule INSTANCE = new ExternalSchedule();
    private static final String KEY_RECENT = "recent_accepted_ms";
    private static final int LIMIT_PER_MINUTE = 5;
    private static final int MAX_PROMPT = 4000;
    private static final String PREFS = "external_schedule";
    private static final long WINDOW_MS = 60000;

    /* JADX INFO: compiled from: ExternalSchedule.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/task/ExternalSchedule$Outcome;", "", "<init>", "(Ljava/lang/String;I)V", "Disabled", "RateLimited", "MissingPrompt", "PromptTooLong", "InvalidTime", "TimeNotFuture", "Scheduled", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Outcome {
        Disabled,
        RateLimited,
        MissingPrompt,
        PromptTooLong,
        InvalidTime,
        TimeNotFuture,
        Scheduled;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Outcome> getEntries() {
            return $ENTRIES;
        }
    }

    private ExternalSchedule() {
    }

    public final synchronized Outcome accept(Context context, String prompt, String at) {
        Object objM9749constructorimpl;
        long jLongValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        FeatureFlags.Companion companion = FeatureFlags.INSTANCE;
        Intrinsics.checkNotNull(applicationContext);
        if (!companion.get(applicationContext).externalSchedule()) {
            Log.w("MikaExternal", "external schedule rejected: disabled");
            return Outcome.Disabled;
        }
        Object obj = null;
        String string = prompt != null ? StringsKt.trim((CharSequence) prompt).toString() : null;
        if (string == null) {
            string = "";
        }
        String str = string;
        if (str.length() == 0) {
            Log.w("MikaExternal", "external schedule rejected: missing prompt");
            return Outcome.MissingPrompt;
        }
        if (str.length() > 4000) {
            Log.w("MikaExternal", "external schedule rejected: prompt too long");
            return Outcome.PromptTooLong;
        }
        if (at == null) {
            jLongValue = System.currentTimeMillis();
        } else {
            try {
                Result.Companion companion2 = Result.INSTANCE;
                ExternalSchedule externalSchedule = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Long.valueOf(Instant.parse(StringsKt.trim((CharSequence) at).toString()).toEpochMilli()));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
                obj = objM9749constructorimpl;
            }
            Long l = (Long) obj;
            if (l == null) {
                Log.w("MikaExternal", "external schedule rejected: invalid time");
                return Outcome.InvalidTime;
            }
            if (l.longValue() <= System.currentTimeMillis()) {
                Log.w("MikaExternal", "external schedule rejected: time not future");
                return Outcome.TimeNotFuture;
            }
            jLongValue = l.longValue();
        }
        long j = jLongValue;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(PREFS, 0);
        Intrinsics.checkNotNull(sharedPreferences);
        if (!allowNow(sharedPreferences)) {
            Log.w("MikaExternal", "external schedule rejected: rate limited");
            return Outcome.RateLimited;
        }
        String strNewConversation = ConversationStore.INSTANCE.shared(applicationContext).newConversation();
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        TriggerDefinition triggerDefinition = new TriggerDefinition(string2, strNewConversation, str, j, (Long) null, (String) null, false, false, (Boolean) null, (String) null, (String) null, (String) null, (List) null, (ConditionNotify) null, (Long) null, (String) null, (String) null, (Long) null, (Long) null, (List) null, TriggerSource.External, 1048560, (DefaultConstructorMarker) null);
        TriggerRuntime.schedule$default(TriggerRuntime.INSTANCE, applicationContext, triggerDefinition, false, 4, null);
        Log.i("MikaExternal", "external schedule accepted: id=" + triggerDefinition.getId() + " at=" + j);
        return Outcome.Scheduled;
    }

    private final boolean allowNow(SharedPreferences prefs) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = prefs.getString(KEY_RECENT, "");
        List listSplit$default = StringsKt.split$default((CharSequence) (string != null ? string : ""), new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Long longOrNull = StringsKt.toLongOrNull((String) it.next());
            if (longOrNull != null) {
                arrayList.add(longOrNull);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (jCurrentTimeMillis - ((Number) obj).longValue() < 60000) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.size() >= 5) {
            return false;
        }
        prefs.edit().putString(KEY_RECENT, CollectionsKt.joinToString$default(CollectionsKt.plus((Collection<? extends Long>) arrayList3, Long.valueOf(jCurrentTimeMillis)), ",", null, null, 0, null, null, 62, null)).apply();
        return true;
    }
}
