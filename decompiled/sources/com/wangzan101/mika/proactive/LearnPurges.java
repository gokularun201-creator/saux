package com.wangzan101.mika.proactive;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearnTypes.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004H\u0016R\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/proactive/LearnPurges;", "", "topicPurges", "", "", "getTopicPurges", "()Ljava/util/Set;", "setTopicPurges", "(Ljava/util/Set;)V", "contactPurges", "getContactPurges", "setContactPurges", "addToTopicsAndContacts", "", "mark", "digestPurges", "getDigestPurges", "setDigestPurges", "journalPurges", "getJournalPurges", "setJournalPurges", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LearnPurges {
    void addToTopicsAndContacts(String mark);

    Set<String> getContactPurges();

    Set<String> getDigestPurges();

    Set<String> getJournalPurges();

    Set<String> getTopicPurges();

    void setContactPurges(Set<String> set);

    void setDigestPurges(Set<String> set);

    void setJournalPurges(Set<String> set);

    void setTopicPurges(Set<String> set);

    /* JADX INFO: compiled from: LearnTypes.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void addToTopicsAndContacts(LearnPurges learnPurges, String mark) {
            Intrinsics.checkNotNullParameter(mark, "mark");
            learnPurges.setContactPurges(SetsKt.plus((Set<? extends String>) SetsKt.minus(learnPurges.getContactPurges(), mark), mark));
            learnPurges.setTopicPurges(SetsKt.plus((Set<? extends String>) SetsKt.minus(learnPurges.getTopicPurges(), mark), mark));
        }
    }
}
