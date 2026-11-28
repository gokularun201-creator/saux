package com.wangzan101.mika.proactive;

import android.content.SharedPreferences;
import com.wangzan101.mika.core.proactive.TriageConsent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ProactivePrefs.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 O2\u00020\u00012\u00020\u0002:\u0001OB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010@\u001a\u00020\u00182\u0006\u0010A\u001a\u00020\u0011H\u0016J\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00110+2\u0006\u0010C\u001a\u00020\u0011H\u0002J\"\u0010D\u001a\u00020E*\u00020E2\u0006\u0010C\u001a\u00020\u00112\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00110+H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR(\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u001f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010%\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u001f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R(\u0010(\u001a\u0004\u0018\u00010\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R0\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00110+2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00110+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R0\u00101\u001a\b\u0012\u0004\u0012\u00020\u00110+2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00110+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R@\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b\u0018\u0001042\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b\u0018\u0001048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R0\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00110+2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00110+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b;\u0010.\"\u0004\b<\u00100R0\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00110+2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00110+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b>\u0010.\"\u0004\b?\u00100R0\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00110+2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00110+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bG\u0010.\"\u0004\bH\u00100R0\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00110+2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00110+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bJ\u0010.\"\u0004\bK\u00100R0\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00110+2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00110+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bM\u0010.\"\u0004\bN\u00100¨\u0006P"}, d2 = {"Lcom/wangzan101/mika/proactive/ProactivePrefs;", "Lcom/wangzan101/mika/proactive/LearnPurges;", "Lcom/wangzan101/mika/proactive/AllowRevokes;", "prefs", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "v", "", "enabledAtMs", "getEnabledAtMs", "()J", "setEnabledAtMs", "(J)V", "lastLockedAtMs", "getLastLockedAtMs", "setLastLockedAtMs", "", "dedup", "getDedup", "()Ljava/lang/String;", "setDedup", "(Ljava/lang/String;)V", "clearDedup", "", "Lcom/wangzan101/mika/core/proactive/TriageConsent;", "consent", "getConsent", "()Lcom/wangzan101/mika/core/proactive/TriageConsent;", "setConsent", "(Lcom/wangzan101/mika/core/proactive/TriageConsent;)V", "", "learnSensitive", "getLearnSensitive", "()Z", "setLearnSensitive", "(Z)V", "learnDigest", "getLearnDigest", "setLearnDigest", "learnLevel", "getLearnLevel", "setLearnLevel", "", "learnHigh", "getLearnHigh", "()Ljava/util/Set;", "setLearnHigh", "(Ljava/util/Set;)V", "learnOptOut", "getLearnOptOut", "setLearnOptOut", "Lkotlin/Pair;", "hintTalk", "getHintTalk", "()Lkotlin/Pair;", "setHintTalk", "(Lkotlin/Pair;)V", "topicPurges", "getTopicPurges", "setTopicPurges", "contactPurges", "getContactPurges", "setContactPurges", "addToTopicsAndContacts", "mark", "ordered", "key", "putOrdered", "Landroid/content/SharedPreferences$Editor;", "digestPurges", "getDigestPurges", "setDigestPurges", "journalPurges", "getJournalPurges", "setJournalPurges", "allowRevoked", "getAllowRevoked", "setAllowRevoked", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProactivePrefs implements LearnPurges, AllowRevokes {
    private static final String ALLOW_REVOKED = "allow_revoked";
    private static final String CONSENT_MODEL = "triage_consent_model";
    private static final String CONSENT_PROVIDER = "triage_consent_provider";
    private static final String DEDUP = "dedup_v2";
    private static final String ENABLED_AT = "enabled_at_ms";
    public static final String FILE = "proactive";
    private static final String HINT_TALK_DAY = "hint_talk_day";
    private static final String HINT_TALK_ID = "hint_talk_id";
    private static final String LAST_LOCKED_AT = "last_locked_at_ms";
    private static final String LEARN_DIGEST = "learn_digest";
    private static final String LEARN_HIGH = "learn_high";
    private static final String LEARN_LEVEL = "learn_level";
    private static final String LEARN_OPT_OUT = "learn_opt_out";
    private static final String LEARN_PURGE_CONTACTS = "learn_purge_contacts";
    private static final String LEARN_PURGE_DIGEST = "learn_purge_digest";
    private static final String LEARN_PURGE_JOURNAL = "learn_purge_journal";
    private static final String LEARN_PURGE_TOPICS = "learn_purge_topics";
    private static final String LEARN_SENSITIVE = "learn_sensitive";
    private static final String ORDER = "_order";
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    public ProactivePrefs(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.prefs = prefs;
    }

    public final long getEnabledAtMs() {
        return this.prefs.getLong(ENABLED_AT, 0L);
    }

    public final void setEnabledAtMs(long j) {
        this.prefs.edit().putLong(ENABLED_AT, j).apply();
    }

    public final long getLastLockedAtMs() {
        return this.prefs.getLong(LAST_LOCKED_AT, 0L);
    }

    public final void setLastLockedAtMs(long j) {
        this.prefs.edit().putLong(LAST_LOCKED_AT, j).apply();
    }

    public final String getDedup() {
        return this.prefs.getString(DEDUP, null);
    }

    public final void setDedup(String str) {
        this.prefs.edit().putString(DEDUP, str).apply();
    }

    public final void clearDedup() {
        this.prefs.edit().remove(DEDUP).apply();
    }

    public final TriageConsent getConsent() {
        String string;
        String string2 = this.prefs.getString(CONSENT_PROVIDER, null);
        if (string2 == null || (string = this.prefs.getString(CONSENT_MODEL, null)) == null) {
            return null;
        }
        return new TriageConsent(string2, string);
    }

    public final void setConsent(TriageConsent triageConsent) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        if (triageConsent == null) {
            editorEdit.remove(CONSENT_PROVIDER).remove(CONSENT_MODEL);
        } else {
            editorEdit.putString(CONSENT_PROVIDER, triageConsent.getProviderId()).putString(CONSENT_MODEL, triageConsent.getModel());
        }
        editorEdit.commit();
    }

    public final boolean getLearnSensitive() {
        return this.prefs.getBoolean(LEARN_SENSITIVE, false);
    }

    public final void setLearnSensitive(boolean z) {
        this.prefs.edit().putBoolean(LEARN_SENSITIVE, z).commit();
    }

    public final boolean getLearnDigest() {
        return this.prefs.getBoolean(LEARN_DIGEST, false);
    }

    public final void setLearnDigest(boolean z) {
        this.prefs.edit().putBoolean(LEARN_DIGEST, z).commit();
    }

    public final String getLearnLevel() {
        return this.prefs.getString(LEARN_LEVEL, null);
    }

    public final void setLearnLevel(String str) {
        this.prefs.edit().putString(LEARN_LEVEL, str).commit();
    }

    public final Set<String> getLearnHigh() {
        Set<String> stringSet = this.prefs.getStringSet(LEARN_HIGH, null);
        Set<String> set = stringSet != null ? CollectionsKt.toSet(stringSet) : null;
        return set == null ? SetsKt.emptySet() : set;
    }

    public final void setLearnHigh(Set<String> v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.prefs.edit().putStringSet(LEARN_HIGH, new HashSet(v)).commit();
    }

    public final Set<String> getLearnOptOut() {
        Set<String> stringSet = this.prefs.getStringSet(LEARN_OPT_OUT, null);
        Set<String> set = stringSet != null ? CollectionsKt.toSet(stringSet) : null;
        return set == null ? SetsKt.emptySet() : set;
    }

    public final void setLearnOptOut(Set<String> v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.prefs.edit().putStringSet(LEARN_OPT_OUT, new HashSet(v)).commit();
    }

    public final Pair<String, Long> getHintTalk() {
        String string = this.prefs.getString(HINT_TALK_ID, null);
        if (string == null) {
            return null;
        }
        return TuplesKt.to(string, Long.valueOf(this.prefs.getLong(HINT_TALK_DAY, Long.MIN_VALUE)));
    }

    public final void setHintTalk(Pair<String, Long> pair) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        if (pair == null) {
            editorEdit.remove(HINT_TALK_ID).remove(HINT_TALK_DAY);
        } else {
            editorEdit.putString(HINT_TALK_ID, pair.getFirst()).putLong(HINT_TALK_DAY, pair.getSecond().longValue());
        }
        editorEdit.apply();
    }

    @Override // com.wangzan101.mika.proactive.LearnPurges
    public Set<String> getTopicPurges() {
        return ordered(LEARN_PURGE_TOPICS);
    }

    @Override // com.wangzan101.mika.proactive.LearnPurges
    public void setTopicPurges(Set<String> v) {
        Intrinsics.checkNotNullParameter(v, "v");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        putOrdered(editorEdit, LEARN_PURGE_TOPICS, v).commit();
    }

    @Override // com.wangzan101.mika.proactive.LearnPurges
    public Set<String> getContactPurges() {
        return ordered(LEARN_PURGE_CONTACTS);
    }

    @Override // com.wangzan101.mika.proactive.LearnPurges
    public void setContactPurges(Set<String> v) {
        Intrinsics.checkNotNullParameter(v, "v");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        putOrdered(editorEdit, LEARN_PURGE_CONTACTS, v).commit();
    }

    @Override // com.wangzan101.mika.proactive.LearnPurges
    public void addToTopicsAndContacts(String mark) {
        Intrinsics.checkNotNullParameter(mark, "mark");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        putOrdered(putOrdered(editorEdit, LEARN_PURGE_TOPICS, SetsKt.plus((Set<? extends String>) SetsKt.minus(getTopicPurges(), mark), mark)), LEARN_PURGE_CONTACTS, SetsKt.plus((Set<? extends String>) SetsKt.minus(getContactPurges(), mark), mark)).commit();
    }

    private final Set<String> ordered(String key) {
        List listSplit$default;
        ArrayList arrayListEmptyList = null;
        Set<String> stringSet = this.prefs.getStringSet(key, null);
        Set<String> set = stringSet != null ? CollectionsKt.toSet(stringSet) : null;
        if (set == null) {
            set = SetsKt.emptySet();
        }
        String string = this.prefs.getString(key + ORDER, null);
        if (string != null && (listSplit$default = StringsKt.split$default((CharSequence) string, new char[]{'\n'}, false, 0, 6, (Object) null)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            arrayListEmptyList = arrayList;
        }
        if (arrayListEmptyList == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        return (arrayListEmptyList.size() == set.size() && Intrinsics.areEqual(CollectionsKt.toSet(arrayListEmptyList), set)) ? new LinkedHashSet(arrayListEmptyList) : set;
    }

    private final SharedPreferences.Editor putOrdered(SharedPreferences.Editor editor, String str, Set<String> set) {
        SharedPreferences.Editor editorPutString = editor.putStringSet(str, new HashSet(set)).putString(str + ORDER, CollectionsKt.joinToString$default(set, StringUtils.LF, null, null, 0, null, null, 62, null));
        Intrinsics.checkNotNullExpressionValue(editorPutString, "putString(...)");
        return editorPutString;
    }

    @Override // com.wangzan101.mika.proactive.LearnPurges
    public Set<String> getDigestPurges() {
        Set<String> stringSet = this.prefs.getStringSet(LEARN_PURGE_DIGEST, null);
        Set<String> set = stringSet != null ? CollectionsKt.toSet(stringSet) : null;
        return set == null ? SetsKt.emptySet() : set;
    }

    @Override // com.wangzan101.mika.proactive.LearnPurges
    public void setDigestPurges(Set<String> v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.prefs.edit().putStringSet(LEARN_PURGE_DIGEST, new HashSet(v)).commit();
    }

    @Override // com.wangzan101.mika.proactive.LearnPurges
    public Set<String> getJournalPurges() {
        Set<String> stringSet = this.prefs.getStringSet(LEARN_PURGE_JOURNAL, null);
        Set<String> set = stringSet != null ? CollectionsKt.toSet(stringSet) : null;
        return set == null ? SetsKt.emptySet() : set;
    }

    @Override // com.wangzan101.mika.proactive.LearnPurges
    public void setJournalPurges(Set<String> v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.prefs.edit().putStringSet(LEARN_PURGE_JOURNAL, new HashSet(v)).commit();
    }

    @Override // com.wangzan101.mika.proactive.AllowRevokes
    public Set<String> getAllowRevoked() {
        Set<String> stringSet = this.prefs.getStringSet(ALLOW_REVOKED, null);
        Set<String> set = stringSet != null ? CollectionsKt.toSet(stringSet) : null;
        return set == null ? SetsKt.emptySet() : set;
    }

    @Override // com.wangzan101.mika.proactive.AllowRevokes
    public void setAllowRevoked(Set<String> v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.prefs.edit().putStringSet(ALLOW_REVOKED, new HashSet(v)).commit();
    }
}
