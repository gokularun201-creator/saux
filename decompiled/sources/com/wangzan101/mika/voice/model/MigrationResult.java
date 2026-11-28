package com.wangzan101.mika.voice.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyVoiceMigration.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/voice/model/MigrationResult;", "", "AlreadyMigrated", "Migrated", "Failed", "Lcom/wangzan101/mika/voice/model/MigrationResult$AlreadyMigrated;", "Lcom/wangzan101/mika/voice/model/MigrationResult$Failed;", "Lcom/wangzan101/mika/voice/model/MigrationResult$Migrated;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MigrationResult {

    /* JADX INFO: compiled from: LegacyVoiceMigration.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/model/MigrationResult$AlreadyMigrated;", "Lcom/wangzan101/mika/voice/model/MigrationResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AlreadyMigrated implements MigrationResult {
        public static final int $stable = 0;
        public static final AlreadyMigrated INSTANCE = new AlreadyMigrated();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AlreadyMigrated)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1710282684;
        }

        public String toString() {
            return "AlreadyMigrated";
        }

        private AlreadyMigrated() {
        }
    }

    /* JADX INFO: compiled from: LegacyVoiceMigration.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/model/MigrationResult$Migrated;", "Lcom/wangzan101/mika/voice/model/MigrationResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Migrated implements MigrationResult {
        public static final int $stable = 0;
        public static final Migrated INSTANCE = new Migrated();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Migrated)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 807684038;
        }

        public String toString() {
            return "Migrated";
        }

        private Migrated() {
        }
    }

    /* JADX INFO: compiled from: LegacyVoiceMigration.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/model/MigrationResult$Failed;", "Lcom/wangzan101/mika/voice/model/MigrationResult;", "error", "Lcom/wangzan101/mika/voice/model/VoiceModelError;", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceModelError;)V", "getError", "()Lcom/wangzan101/mika/voice/model/VoiceModelError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements MigrationResult {
        public static final int $stable = 8;
        private final VoiceModelError error;

        public static /* synthetic */ Failed copy$default(Failed failed, VoiceModelError voiceModelError, int i, Object obj) {
            if ((i & 1) != 0) {
                voiceModelError = failed.error;
            }
            return failed.copy(voiceModelError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VoiceModelError getError() {
            return this.error;
        }

        public final Failed copy(VoiceModelError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failed(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.areEqual(this.error, ((Failed) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Failed(error=" + this.error + ")";
        }

        public Failed(VoiceModelError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final VoiceModelError getError() {
            return this.error;
        }
    }
}
