package com.wangzan101.mika.task;

import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.core.remote.TaskFile;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: PhoneTaskFiles.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"remoteFile", "Lcom/wangzan101/mika/core/remote/TaskFile;", "Lcom/wangzan101/mika/chat/SharedFile;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PhoneTaskFilesKt {
    public static final TaskFile remoteFile(SharedFile sharedFile) {
        Intrinsics.checkNotNullParameter(sharedFile, "<this>");
        byte[] bytes = sharedFile.getUri().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String string = UUID.nameUUIDFromBytes(bytes).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new TaskFile(string, sharedFile.getName(), sharedFile.getSize(), sharedFile.getSha256());
    }
}
