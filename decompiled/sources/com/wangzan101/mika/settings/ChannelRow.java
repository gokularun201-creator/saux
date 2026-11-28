package com.wangzan101.mika.settings;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationOverview.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/settings/ChannelRow;", "", "channelId", "", "level", "Lcom/wangzan101/mika/settings/ChannelLevel;", "warn", "", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/settings/ChannelLevel;Z)V", "getChannelId", "()Ljava/lang/String;", "getLevel", "()Lcom/wangzan101/mika/settings/ChannelLevel;", "getWarn", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChannelRow {
    public static final int $stable = 0;
    private final String channelId;
    private final ChannelLevel level;
    private final boolean warn;

    public static /* synthetic */ ChannelRow copy$default(ChannelRow channelRow, String str, ChannelLevel channelLevel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = channelRow.channelId;
        }
        if ((i & 2) != 0) {
            channelLevel = channelRow.level;
        }
        if ((i & 4) != 0) {
            z = channelRow.warn;
        }
        return channelRow.copy(str, channelLevel, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ChannelLevel getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getWarn() {
        return this.warn;
    }

    public final ChannelRow copy(String channelId, ChannelLevel level, boolean warn) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(level, "level");
        return new ChannelRow(channelId, level, warn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelRow)) {
            return false;
        }
        ChannelRow channelRow = (ChannelRow) other;
        return Intrinsics.areEqual(this.channelId, channelRow.channelId) && this.level == channelRow.level && this.warn == channelRow.warn;
    }

    public int hashCode() {
        return (((this.channelId.hashCode() * 31) + this.level.hashCode()) * 31) + Boolean.hashCode(this.warn);
    }

    public String toString() {
        return "ChannelRow(channelId=" + this.channelId + ", level=" + this.level + ", warn=" + this.warn + ")";
    }

    public ChannelRow(String channelId, ChannelLevel level, boolean z) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(level, "level");
        this.channelId = channelId;
        this.level = level;
        this.warn = z;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final ChannelLevel getLevel() {
        return this.level;
    }

    public final boolean getWarn() {
        return this.warn;
    }
}
