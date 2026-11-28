package com.wangzan101.mika.task.ui;

import android.content.Context;
import android.net.Uri;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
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
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RunTimelineScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.RunTimelineScreenKt$RunTimelineScreen$saveLog$1$1$1$saved$1", f = "RunTimelineScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunTimelineScreenKt$RunTimelineScreen$saveLog$1$1$1$saved$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Uri $uri;
    final /* synthetic */ RunTimelineViewModel $vm;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunTimelineScreenKt$RunTimelineScreen$saveLog$1$1$1$saved$1(RunTimelineViewModel runTimelineViewModel, Context context, Uri uri, Continuation<? super RunTimelineScreenKt$RunTimelineScreen$saveLog$1$1$1$saved$1> continuation) {
        super(2, continuation);
        this.$vm = runTimelineViewModel;
        this.$context = context;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunTimelineScreenKt$RunTimelineScreen$saveLog$1$1$1$saved$1 runTimelineScreenKt$RunTimelineScreen$saveLog$1$1$1$saved$1 = new RunTimelineScreenKt$RunTimelineScreen$saveLog$1$1$1$saved$1(this.$vm, this.$context, this.$uri, continuation);
        runTimelineScreenKt$RunTimelineScreen$saveLog$1$1$1$saved$1.L$0 = obj;
        return runTimelineScreenKt$RunTimelineScreen$saveLog$1$1$1$saved$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((RunTimelineScreenKt$RunTimelineScreen$saveLog$1$1$1$saved$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        RunTimelineViewModel runTimelineViewModel = this.$vm;
        Context context = this.$context;
        Uri uri = this.$uri;
        try {
            Result.Companion companion = Result.INSTANCE;
            String strUsageLog = runTimelineViewModel.usageLog();
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri, "wt");
            if (outputStreamOpenOutputStream == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            Writer outputStreamWriter = new OutputStreamWriter(outputStreamOpenOutputStream, Charsets.UTF_8);
            BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
            try {
                bufferedWriter.write(strUsageLog);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedWriter, null);
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedWriter, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
        return Boxing.boxBoolean(Result.m9756isSuccessimpl(objM9749constructorimpl));
    }
}
