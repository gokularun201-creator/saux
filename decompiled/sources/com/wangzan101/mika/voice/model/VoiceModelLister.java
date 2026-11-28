package com.wangzan101.mika.voice.model;

import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: VoiceModelLists.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH¦@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelLister;", "", "list", "Lcom/wangzan101/mika/voice/model/VoiceListing;", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/voice/model/VoiceService;", "credentials", "Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "models", "", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "(Lcom/wangzan101/mika/voice/model/VoiceService;Lcom/wangzan101/mika/voice/model/VoiceCredentials;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceModelLister {
    Object list(VoiceService voiceService, VoiceCredentials voiceCredentials, List<VoiceModel> list, Continuation<? super VoiceListing> continuation);
}
