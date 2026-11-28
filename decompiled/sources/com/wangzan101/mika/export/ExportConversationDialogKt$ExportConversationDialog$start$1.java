package com.wangzan101.mika.export;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.export.ExportContent;
import com.wangzan101.mika.core.export.ExportPresentation;
import com.wangzan101.mika.core.export.ExportProgress;
import com.wangzan101.mika.core.export.ExportSelection;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ExportConversationDialog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$start$1", f = "ExportConversationDialog.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
final class ExportConversationDialogKt$ExportConversationDialog$start$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $failure$delegate;
    final /* synthetic */ Handler $handler;
    final /* synthetic */ MutableState<Job> $job$delegate;
    final /* synthetic */ MutableState<ExportOutcome> $outcome$delegate;
    final /* synthetic */ MutableState<ExportProgress> $progress$delegate;
    final /* synthetic */ ExportRequest $request;
    final /* synthetic */ MutableState<Boolean> $running$delegate;
    final /* synthetic */ String $title;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ExportConversationDialogKt$ExportConversationDialog$start$1(Context context, ExportRequest exportRequest, String str, Uri uri, Handler handler, MutableState<ExportProgress> mutableState, MutableState<ExportOutcome> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<Job> mutableState5, Continuation<? super ExportConversationDialogKt$ExportConversationDialog$start$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$request = exportRequest;
        this.$title = str;
        this.$uri = uri;
        this.$handler = handler;
        this.$progress$delegate = mutableState;
        this.$outcome$delegate = mutableState2;
        this.$failure$delegate = mutableState3;
        this.$running$delegate = mutableState4;
        this.$job$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExportConversationDialogKt$ExportConversationDialog$start$1(this.$context, this.$request, this.$title, this.$uri, this.$handler, this.$progress$delegate, this.$outcome$delegate, this.$failure$delegate, this.$running$delegate, this.$job$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ExportConversationDialogKt$ExportConversationDialog$start$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<Job> mutableState;
        Job job;
        Object objExport;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ExportRuntime exportRuntime = new ExportRuntime(this.$context);
                    ConversationExportSource source = this.$request.getSource();
                    String str = this.$title;
                    ExportSelection selection = this.$request.getSelection();
                    ExportContent content = this.$request.getContent();
                    ExportPresentation exportPresentation = new ExportPresentation(null, null, 0, 7, null);
                    String format = this.$request.getFormat();
                    Uri uri = this.$uri;
                    boolean bundle = this.$request.getBundle();
                    final Handler handler = this.$handler;
                    final MutableState<ExportProgress> mutableState2 = this.$progress$delegate;
                    this.label = 1;
                    objExport = exportRuntime.export(source, str, selection, content, exportPresentation, format, uri, bundle, new Function1() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$start$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ExportConversationDialogKt$ExportConversationDialog$start$1.invokeSuspend$lambda$1(handler, mutableState2, (ExportProgress) obj2);
                        }
                    }, this);
                    if (objExport == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objExport = obj;
                }
                this.$outcome$delegate.setValue((ExportOutcome) objExport);
                ExportConversationDialogKt.ExportConversationDialog$lambda$33(this.$running$delegate, false);
                this.$job$delegate.setValue(null);
            } catch (CancellationException unused) {
                job = null;
                ExportConversationDialogKt.ExportConversationDialog$lambda$33(this.$running$delegate, false);
                mutableState = this.$job$delegate;
                mutableState.setValue(job);
            } catch (Exception e) {
                MutableState<String> mutableState3 = this.$failure$delegate;
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                mutableState3.setValue(message);
                ExportConversationDialogKt.ExportConversationDialog$lambda$33(this.$running$delegate, false);
                mutableState = this.$job$delegate;
                job = null;
                mutableState.setValue(job);
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            ExportConversationDialogKt.ExportConversationDialog$lambda$33(this.$running$delegate, false);
            this.$job$delegate.setValue(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(Handler handler, final MutableState mutableState, final ExportProgress exportProgress) {
        handler.post(new Runnable() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$start$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ExportConversationDialogKt.access$ExportConversationDialog$lambda$36(mutableState, exportProgress);
            }
        });
        return Unit.INSTANCE;
    }
}
