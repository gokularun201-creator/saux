package com.wangzan101.mika.voice.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: VoiceCatalog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceCatalogError;", "", "ReadFailed", "UnsupportedSchema", "Lcom/wangzan101/mika/voice/model/VoiceCatalogError$ReadFailed;", "Lcom/wangzan101/mika/voice/model/VoiceCatalogError$UnsupportedSchema;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceCatalogError {

    /* JADX INFO: compiled from: VoiceCatalog.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceCatalogError$ReadFailed;", "Lcom/wangzan101/mika/voice/model/VoiceCatalogError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ReadFailed implements VoiceCatalogError {
        public static final int $stable = 0;
        public static final ReadFailed INSTANCE = new ReadFailed();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReadFailed)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1520501910;
        }

        public String toString() {
            return "ReadFailed";
        }

        private ReadFailed() {
        }
    }

    /* JADX INFO: compiled from: VoiceCatalog.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceCatalogError$UnsupportedSchema;", "Lcom/wangzan101/mika/voice/model/VoiceCatalogError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UnsupportedSchema implements VoiceCatalogError {
        public static final int $stable = 0;
        public static final UnsupportedSchema INSTANCE = new UnsupportedSchema();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnsupportedSchema)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1366887007;
        }

        public String toString() {
            return "UnsupportedSchema";
        }

        private UnsupportedSchema() {
        }
    }
}
