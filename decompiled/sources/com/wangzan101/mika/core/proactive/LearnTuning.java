package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LearnTuning.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b'\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001cX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001cX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LearnTuning;", "", "<init>", "()V", "BUFFER_CAP", "", "BATCH_MAX", "DUE_COUNT", "DUE_AGE_MS", "", "TIMEOUT_MS", "FAILURE_HOLD_MS", "", "getFAILURE_HOLD_MS", "()Ljava/util/List;", "failureHoldMs", "failures", "TITLE_MAX", "TEXT_MAX", "REPEAT_WINDOW_MS", "NEW_LINES_MAX", "EXISTING_MAX", "SIGNALS_MAX", "LABEL_MAX", "DIGIT_RUN_MAX", "DAYS_PER_APP", "APPS_PER_TOPIC", "OPENED_BONUS", "", "DISMISSED_PENALTY", "STABILITY_DAYS", "FORGET_BELOW", "POOL_CAP", "ESTABLISHED_DAYS", "CONTACT_ID", "Lcom/wangzan101/mika/core/proactive/ContactIdStrategy;", "getCONTACT_ID", "()Lcom/wangzan101/mika/core/proactive/ContactIdStrategy;", "CONTACTS_MAX", "CONTACT_NAME_MAX", "CONTACT_DAYS", "CONTACT_TOPICS", "CONTACT_ESTABLISHED_DAYS", "RELATION_MIN_DAYS", "CONTACT_CAP", "TOPIC_BLOCKED_CAP", "TOPIC_MERGED_CAP", "CONTACT_BLOCKED_CAP", "NOTES_BATCH_MAX", "NOTES_DUE_COUNT", "NOTES_DUE_AGE_MS", "NOTES_MAX", "NOTE_MAX", "NOTE_DIGIT_RUN_MAX", "NOTES_KEEP_DAYS", "DAY_NOTES_MAX", "DAY_LINES_MAX", "DAY_LINE_MAX", "BRIEF_MAX_CJK", "BRIEF_MAX", "DAYS_KEEP", "TODAY_AUTO_MIN_NOTES", "TODAY_AUTO_READY_NOTES", "TODAY_AUTO_WAIT_MS", "TODAY_AUTO_INTERVAL_MS", "DAY_TRIES_MAX", "SPAN_INPUT_CHARS", "SPAN_LINES_MAX", "SPAN_LINE_MAX", "SPAN_TIMEOUT_MS", "WEEKS_KEEP_DAYS", "MONTHS_KEEP_DAYS", "SPAN_TRIES_MAX", "DAY_MS", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LearnTuning {
    public static final int APPS_PER_TOPIC = 20;
    public static final int BATCH_MAX = 12;
    public static final int BRIEF_MAX = 120;
    public static final int BRIEF_MAX_CJK = 50;
    public static final int BUFFER_CAP = 200;
    public static final int CONTACTS_MAX = 6;
    public static final int CONTACT_BLOCKED_CAP = 500;
    public static final int CONTACT_CAP = 300;
    public static final int CONTACT_DAYS = 60;
    public static final int CONTACT_ESTABLISHED_DAYS = 3;
    public static final int CONTACT_NAME_MAX = 40;
    public static final int CONTACT_TOPICS = 12;
    public static final long DAYS_KEEP = 35;
    public static final int DAYS_PER_APP = 60;
    public static final int DAY_LINES_MAX = 15;
    public static final int DAY_LINE_MAX = 300;
    public static final long DAY_MS = 86400000;
    public static final int DAY_NOTES_MAX = 60;
    public static final int DAY_TRIES_MAX = 3;
    public static final int DIGIT_RUN_MAX = 5;
    public static final double DISMISSED_PENALTY = 0.25d;
    public static final long DUE_AGE_MS = 1800000;
    public static final int DUE_COUNT = 12;
    public static final int ESTABLISHED_DAYS = 2;
    public static final int EXISTING_MAX = 30;
    public static final double FORGET_BELOW = 0.1d;
    public static final int LABEL_MAX = 24;
    public static final long MONTHS_KEEP_DAYS = 730;
    public static final int NEW_LINES_MAX = 5;
    public static final int NOTES_BATCH_MAX = 20;
    public static final long NOTES_DUE_AGE_MS = 7200000;
    public static final int NOTES_DUE_COUNT = 20;
    public static final long NOTES_KEEP_DAYS = 8;
    public static final int NOTES_MAX = 10;
    public static final int NOTE_DIGIT_RUN_MAX = 6;
    public static final int NOTE_MAX = 240;
    public static final double OPENED_BONUS = 0.5d;
    public static final int POOL_CAP = 300;
    public static final int RELATION_MIN_DAYS = 2;
    public static final long REPEAT_WINDOW_MS = 43200000;
    public static final int SIGNALS_MAX = 8;
    public static final int SPAN_INPUT_CHARS = 16000;
    public static final int SPAN_LINES_MAX = 20;
    public static final int SPAN_LINE_MAX = 300;
    public static final long SPAN_TIMEOUT_MS = 90000;
    public static final int SPAN_TRIES_MAX = 3;
    public static final double STABILITY_DAYS = 7.0d;
    public static final int TEXT_MAX = 200;
    public static final long TIMEOUT_MS = 30000;
    public static final int TITLE_MAX = 120;
    public static final long TODAY_AUTO_INTERVAL_MS = 14400000;
    public static final int TODAY_AUTO_MIN_NOTES = 2;
    public static final int TODAY_AUTO_READY_NOTES = 5;
    public static final long TODAY_AUTO_WAIT_MS = 7200000;
    public static final int TOPIC_BLOCKED_CAP = 500;
    public static final int TOPIC_MERGED_CAP = 500;
    public static final long WEEKS_KEEP_DAYS = 182;
    public static final LearnTuning INSTANCE = new LearnTuning();
    private static final List<Long> FAILURE_HOLD_MS = CollectionsKt.listOf((Object[]) new Long[]{120000L, 300000L, 900000L, 1800000L});
    private static final ContactIdStrategy CONTACT_ID = ContactIdStrategy.Title;

    private LearnTuning() {
    }

    public final List<Long> getFAILURE_HOLD_MS() {
        return FAILURE_HOLD_MS;
    }

    public final long failureHoldMs(int failures) {
        List<Long> list = FAILURE_HOLD_MS;
        return list.get(RangesKt.coerceIn(failures - 1, 0, CollectionsKt.getLastIndex(list))).longValue();
    }

    public final ContactIdStrategy getCONTACT_ID() {
        return CONTACT_ID;
    }
}
