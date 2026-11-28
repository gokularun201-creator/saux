package com.wangzan101.mika.voice.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: VoiceModelEnvironment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/voice/model/MigrationMarker;", "", "markComplete", "", "clear", "None", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MigrationMarker {

    /* JADX INFO: compiled from: VoiceModelEnvironment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void clear(MigrationMarker migrationMarker) {
        }
    }

    void clear();

    void markComplete();

    /* JADX INFO: compiled from: VoiceModelEnvironment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/voice/model/MigrationMarker$None;", "Lcom/wangzan101/mika/voice/model/MigrationMarker;", "<init>", "()V", "markComplete", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class None implements MigrationMarker {
        public static final int $stable = 0;
        public static final None INSTANCE = new None();

        @Override // com.wangzan101.mika.voice.model.MigrationMarker
        public void markComplete() {
        }

        private None() {
        }

        @Override // com.wangzan101.mika.voice.model.MigrationMarker
        public void clear() {
            DefaultImpls.clear(this);
        }
    }
}
