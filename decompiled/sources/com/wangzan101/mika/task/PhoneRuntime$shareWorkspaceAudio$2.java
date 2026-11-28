package com.wangzan101.mika.task;

import android.webkit.MimeTypeMap;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.core.cap.web.WebLimitsKt;
import com.wangzan101.mika.media.AudioShareExporter;
import com.wangzan101.mika.media.ShareableFile;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: PhoneRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/media/ShareableFile;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.PhoneRuntime$shareWorkspaceAudio$2", f = "PhoneRuntime.kt", i = {0}, l = {142, 150}, m = "invokeSuspend", n = {"trimmed"}, s = {"L$0"})
final class PhoneRuntime$shareWorkspaceAudio$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ShareableFile>, Object> {
    final /* synthetic */ String $path;
    Object L$0;
    int label;
    final /* synthetic */ PhoneRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhoneRuntime$shareWorkspaceAudio$2(String str, PhoneRuntime phoneRuntime, Continuation<? super PhoneRuntime$shareWorkspaceAudio$2> continuation) {
        super(2, continuation);
        this.$path = str;
        this.this$0 = phoneRuntime;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhoneRuntime$shareWorkspaceAudio$2(this.$path, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ShareableFile> continuation) {
        return ((PhoneRuntime$shareWorkspaceAudio$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ef  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                string = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        }
        ResultKt.throwOnFailure(obj);
        string = StringsKt.trim((CharSequence) this.$path).toString();
        if (!StringsKt.startsWith$default(string, WebLimitsKt.WORKSPACE_PREFIX, false, 2, (Object) null)) {
            return null;
        }
        String strRemovePrefix = StringsKt.removePrefix(string, (CharSequence) WebLimitsKt.WORKSPACE_PREFIX);
        String str = strRemovePrefix;
        if (str.length() != 0) {
            List<String> listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
            if (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty()) {
                for (String str2 : listSplit$default) {
                    if (str2.length() != 0 && !Intrinsics.areEqual(str2, ".") && !Intrinsics.areEqual(str2, "..")) {
                    }
                }
            }
            SandboxDirs sandboxDirs = new SandboxDirs(this.this$0.service);
            this.L$0 = string;
            this.label = 1;
            obj = sandboxDirs.getTree().shared(new PhoneRuntime$shareWorkspaceAudio$2$bytes$1(sandboxDirs, this.this$0, strRemovePrefix, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return null;
        byte[] bArr = (byte[]) obj;
        if (bArr == null) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = StringsKt.substringAfterLast(string, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
        if (mimeTypeFromExtension == null) {
            mimeTypeFromExtension = "audio/wav";
        } else {
            if (!StringsKt.startsWith$default(mimeTypeFromExtension, "audio/", false, 2, (Object) null)) {
                mimeTypeFromExtension = null;
            }
            if (mimeTypeFromExtension == null) {
                mimeTypeFromExtension = "audio/wav";
            }
        }
        this.L$0 = null;
        this.label = 2;
        obj = new AudioShareExporter(this.this$0.service).save(bArr, mimeTypeFromExtension, StringsKt.substringAfterLast$default(string, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), this);
        return obj == coroutine_suspended ? coroutine_suspended : obj;
    }
}
