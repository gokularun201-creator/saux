package com.wangzan101.mika.voice.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceModelLists.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceListRefresh;", "", "NoList", "Done", "Failed", "Lcom/wangzan101/mika/voice/model/VoiceListRefresh$Done;", "Lcom/wangzan101/mika/voice/model/VoiceListRefresh$Failed;", "Lcom/wangzan101/mika/voice/model/VoiceListRefresh$NoList;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceListRefresh {

    /* JADX INFO: compiled from: VoiceModelLists.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceListRefresh$NoList;", "Lcom/wangzan101/mika/voice/model/VoiceListRefresh;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NoList implements VoiceListRefresh {
        public static final int $stable = 0;
        public static final NoList INSTANCE = new NoList();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoList)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1438334424;
        }

        public String toString() {
            return "NoList";
        }

        private NoList() {
        }
    }

    /* JADX INFO: compiled from: VoiceModelLists.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceListRefresh$Done;", "Lcom/wangzan101/mika/voice/model/VoiceListRefresh;", "models", "", "voices", "<init>", "(II)V", "getModels", "()I", "getVoices", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Done implements VoiceListRefresh {
        public static final int $stable = 0;
        private final int models;
        private final int voices;

        public static /* synthetic */ Done copy$default(Done done, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = done.models;
            }
            if ((i3 & 2) != 0) {
                i2 = done.voices;
            }
            return done.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getModels() {
            return this.models;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getVoices() {
            return this.voices;
        }

        public final Done copy(int models, int voices) {
            return new Done(models, voices);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Done)) {
                return false;
            }
            Done done = (Done) other;
            return this.models == done.models && this.voices == done.voices;
        }

        public int hashCode() {
            return (Integer.hashCode(this.models) * 31) + Integer.hashCode(this.voices);
        }

        public String toString() {
            return "Done(models=" + this.models + ", voices=" + this.voices + ")";
        }

        public Done(int i, int i2) {
            this.models = i;
            this.voices = i2;
        }

        public final int getModels() {
            return this.models;
        }

        public final int getVoices() {
            return this.voices;
        }
    }

    /* JADX INFO: compiled from: VoiceModelLists.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceListRefresh$Failed;", "Lcom/wangzan101/mika/voice/model/VoiceListRefresh;", "error", "Lcom/wangzan101/mika/voice/model/VoiceModelError;", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceModelError;)V", "getError", "()Lcom/wangzan101/mika/voice/model/VoiceModelError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements VoiceListRefresh {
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
