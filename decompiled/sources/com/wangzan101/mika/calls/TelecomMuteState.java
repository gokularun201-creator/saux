package com.wangzan101.mika.calls;

import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TelecomMuteLease.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003J\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/calls/TelecomMuteState;", "", "dedicatedMuteCallback", "", "<init>", "(Z)V", "value", "getValue", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "update", "Lcom/wangzan101/mika/calls/TelecomMuteState$Update;", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/calls/TelecomMuteState$Source;", "muted", "reset", "", "Source", "Update", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TelecomMuteState {
    public static final int $stable = 8;
    private final boolean dedicatedMuteCallback;
    private Boolean value;

    /* JADX INFO: compiled from: TelecomMuteLease.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/calls/TelecomMuteState$Source;", "", "<init>", "(Ljava/lang/String;I)V", "LEGACY_AUDIO", "MUTE_CALLBACK", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Source {
        LEGACY_AUDIO,
        MUTE_CALLBACK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Source> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: TelecomMuteLease.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/calls/TelecomMuteState$Update;", "", "<init>", "(Ljava/lang/String;I)V", "CHANGED", "DUPLICATE", "IGNORED_LEGACY", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Update {
        CHANGED,
        DUPLICATE,
        IGNORED_LEGACY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Update> getEntries() {
            return $ENTRIES;
        }
    }

    public TelecomMuteState(boolean z) {
        this.dedicatedMuteCallback = z;
    }

    public final Boolean getValue() {
        return this.value;
    }

    public final Update update(Source source, boolean muted) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.dedicatedMuteCallback && source == Source.LEGACY_AUDIO && this.value != null) {
            return Update.IGNORED_LEGACY;
        }
        if (Intrinsics.areEqual(this.value, Boolean.valueOf(muted))) {
            return Update.DUPLICATE;
        }
        this.value = Boolean.valueOf(muted);
        return Update.CHANGED;
    }

    public final void reset() {
        this.value = null;
    }
}
