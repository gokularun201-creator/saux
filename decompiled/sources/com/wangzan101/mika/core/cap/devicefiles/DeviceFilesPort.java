package com.wangzan101.mika.core.cap.devicefiles;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.workspace.DeviceFileImport;
import com.wangzan101.mika.core.workspace.DeviceFileSearchQuery;
import com.wangzan101.mika.core.workspace.DeviceFileSearchResult;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DeviceFilesPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@¢\u0006\u0002\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/cap/devicefiles/DeviceFilesPort;", "", "list", "Lcom/wangzan101/mika/core/cap/devicefiles/DeviceFilePage;", "path", "", "cursor", "limit", "", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importFile", "Lcom/wangzan101/mika/core/workspace/DeviceFileImport;", VoiceVendors.F_WORKSPACE, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "search", "Lcom/wangzan101/mika/core/workspace/DeviceFileSearchResult;", SearchIntents.EXTRA_QUERY, "Lcom/wangzan101/mika/core/workspace/DeviceFileSearchQuery;", "(Lcom/wangzan101/mika/core/workspace/DeviceFileSearchQuery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listDirectoryHints", "", "Lcom/wangzan101/mika/core/cap/devicefiles/DeviceDirectoryHint;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDirectoryDescription", "description", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DeviceFilesPort {
    Object importFile(String str, String str2, Continuation<? super DeviceFileImport> continuation);

    Object list(String str, String str2, int i, Continuation<? super DeviceFilePage> continuation);

    Object listDirectoryHints(Continuation<? super List<DeviceDirectoryHint>> continuation);

    Object search(DeviceFileSearchQuery deviceFileSearchQuery, Continuation<? super DeviceFileSearchResult> continuation);

    Object updateDirectoryDescription(String str, String str2, Continuation<? super DeviceDirectoryHint> continuation);

    /* JADX INFO: compiled from: DeviceFilesPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object listDirectoryHints(DeviceFilesPort deviceFilesPort, Continuation<? super List<DeviceDirectoryHint>> continuation) throws SandboxError {
            throw new SandboxError("unsupported", "Directory hints are unavailable.", true);
        }

        public static Object updateDirectoryDescription(DeviceFilesPort deviceFilesPort, String str, String str2, Continuation<? super DeviceDirectoryHint> continuation) throws SandboxError {
            throw new SandboxError("unsupported", "Directory hints are unavailable.", true);
        }
    }
}
