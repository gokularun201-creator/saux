package com.wangzan101.mika.task;

import com.wangzan101.mika.core.cap.transcribe.TranscribePort;
import com.wangzan101.mika.core.model.usage.DeepSeekPriceCache;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.voice.model.SttSelectionController;
import com.wangzan101.mika.voice.model.VoiceModelError;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskRun.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a \u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0000\u001a \u0010\u0006\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0000\u001a8\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H\u0000\"\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"restorePipSound", "", "takeover", "Lcom/wangzan101/mika/takeover/Takeover;", "restorePhone", "Lkotlin/Function0;", "mutePipSound", "mutePhone", "taskTranscribePort", "Lcom/wangzan101/mika/core/cap/transcribe/TranscribePort;", "origin", "Lcom/wangzan101/mika/core/run/RunOrigin;", "stt", "Lcom/wangzan101/mika/voice/model/SttSelectionController;", "legacyPort", "migratedPort", "deepSeekPrices", "Lcom/wangzan101/mika/core/model/usage/DeepSeekPriceCache;", "getDeepSeekPrices", "()Lcom/wangzan101/mika/core/model/usage/DeepSeekPriceCache;", "deepSeekPrices$delegate", "Lkotlin/Lazy;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskRunKt {
    private static final Lazy deepSeekPrices$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskRunKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TaskRunKt.deepSeekPrices_delegate$lambda$0();
        }
    });

    public static final void restorePipSound(Takeover takeover, Function0<Unit> restorePhone) {
        Intrinsics.checkNotNullParameter(restorePhone, "restorePhone");
        if (takeover == null || !takeover.unmute()) {
            restorePhone.invoke();
        }
    }

    public static final void mutePipSound(Takeover takeover, Function0<Unit> mutePhone) {
        Intrinsics.checkNotNullParameter(mutePhone, "mutePhone");
        if (takeover == null || !takeover.muteBack()) {
            mutePhone.invoke();
        }
    }

    public static final TranscribePort taskTranscribePort(RunOrigin origin, SttSelectionController stt, Function0<? extends TranscribePort> legacyPort, Function0<? extends TranscribePort> migratedPort) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(stt, "stt");
        Intrinsics.checkNotNullParameter(legacyPort, "legacyPort");
        Intrinsics.checkNotNullParameter(migratedPort, "migratedPort");
        if (origin != RunOrigin.Ui) {
            return null;
        }
        if (!stt.getMigrated()) {
            return legacyPort.invoke();
        }
        try {
            if (stt.batchModel() == null) {
                return null;
            }
            return migratedPort.invoke();
        } catch (VoiceModelError unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final DeepSeekPriceCache deepSeekPrices_delegate$lambda$0() {
        return new DeepSeekPriceCache(ProviderStore.INSTANCE.getModelHttp(), null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeepSeekPriceCache getDeepSeekPrices() {
        return (DeepSeekPriceCache) deepSeekPrices$delegate.getValue();
    }
}
