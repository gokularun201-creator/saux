package com.wangzan101.mika.core.cap.sandbox;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.workspace.DeviceFileImport;
import com.wangzan101.mika.voice.model.VoiceVendors;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FolderFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/FolderFileImporter;", "", "importFile", "Lcom/wangzan101/mika/core/workspace/DeviceFileImport;", "path", "", VoiceVendors.F_WORKSPACE, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FolderFileImporter {
    Object importFile(String str, String str2, Continuation<? super DeviceFileImport> continuation);
}
