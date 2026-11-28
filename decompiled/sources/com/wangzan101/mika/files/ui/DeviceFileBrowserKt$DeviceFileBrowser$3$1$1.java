package com.wangzan101.mika.files.ui;

import com.wangzan101.mika.core.workspace.DeviceFileImport;
import com.wangzan101.mika.task.AndroidDeviceFiles;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DeviceFileBrowser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class DeviceFileBrowserKt$DeviceFileBrowser$3$1$1 extends FunctionReferenceImpl implements Function3<String, String, Continuation<? super DeviceFileImport>, Object>, SuspendFunction {
    DeviceFileBrowserKt$DeviceFileBrowser$3$1$1(Object obj) {
        super(3, obj, AndroidDeviceFiles.class, "importFile", "importFile(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(String str, String str2, Continuation<? super DeviceFileImport> continuation) {
        return ((AndroidDeviceFiles) this.receiver).importFile(str, str2, continuation);
    }
}
