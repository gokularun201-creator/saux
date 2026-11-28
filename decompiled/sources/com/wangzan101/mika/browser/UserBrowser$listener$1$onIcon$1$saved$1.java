package com.wangzan101.mika.browser;

import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UserBrowser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.browser.UserBrowser$listener$1$onIcon$1$saved$1", f = "UserBrowser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class UserBrowser$listener$1$onIcon$1$saved$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
    final /* synthetic */ Bitmap $scaled;
    final /* synthetic */ List<String> $targets;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UserBrowser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserBrowser$listener$1$onIcon$1$saved$1(List<String> list, UserBrowser userBrowser, Bitmap bitmap, Continuation<? super UserBrowser$listener$1$onIcon$1$saved$1> continuation) {
        super(2, continuation);
        this.$targets = list;
        this.this$0 = userBrowser;
        this.$scaled = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UserBrowser$listener$1$onIcon$1$saved$1 userBrowser$listener$1$onIcon$1$saved$1 = new UserBrowser$listener$1$onIcon$1$saved$1(this.$targets, this.this$0, this.$scaled, continuation);
        userBrowser$listener$1$onIcon$1$saved$1.L$0 = obj;
        return userBrowser$listener$1$onIcon$1$saved$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
        return ((UserBrowser$listener$1$onIcon$1$saved$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<String> list = this.$targets;
        UserBrowser userBrowser = this.this$0;
        Bitmap bitmap = this.$scaled;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            String str = (String) obj2;
            try {
                Result.Companion companion = Result.INSTANCE;
                File fileIconFile = userBrowser.getLooks().iconFile(str);
                File parentFile = fileIconFile.getParentFile();
                if (parentFile != null) {
                    Boxing.boxBoolean(parentFile.mkdirs());
                }
                FileOutputStream fileOutputStream = new FileOutputStream(fileIconFile);
                try {
                    boolean zCompress = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(zCompress));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = boolBoxBoolean;
            }
            if (((Boolean) objM9749constructorimpl).booleanValue()) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
