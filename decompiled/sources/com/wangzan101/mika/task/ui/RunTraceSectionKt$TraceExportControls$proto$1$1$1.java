package com.wangzan101.mika.task.ui;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableIntState;
import com.wangzan101.mika.chat.ui.DrawerStylesKt;
import com.wangzan101.mika.core.run.trace.TraceArchive;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RunTraceSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.RunTraceSectionKt$TraceExportControls$proto$1$1$1", f = "RunTraceSection.kt", i = {}, l = {DrawerStylesKt.MENU_OUT_MS}, m = "invokeSuspend", n = {}, s = {})
final class RunTraceSectionKt$TraceExportControls$proto$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TraceArchive $archive;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableIntState $result$delegate;
    final /* synthetic */ Uri $uri;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunTraceSectionKt$TraceExportControls$proto$1$1$1(TraceArchive traceArchive, Context context, Uri uri, MutableIntState mutableIntState, Continuation<? super RunTraceSectionKt$TraceExportControls$proto$1$1$1> continuation) {
        super(2, continuation);
        this.$archive = traceArchive;
        this.$context = context;
        this.$uri = uri;
        this.$result$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RunTraceSectionKt$TraceExportControls$proto$1$1$1(this.$archive, this.$context, this.$uri, this.$result$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RunTraceSectionKt$TraceExportControls$proto$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableIntState mutableIntState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableIntState mutableIntState2 = this.$result$delegate;
            TraceArchive traceArchive = this.$archive;
            final Context context = this.$context;
            final Uri uri = this.$uri;
            this.L$0 = mutableIntState2;
            this.label = 1;
            Object objSaveTrace = RunTraceSectionKt.saveTrace(traceArchive, false, new Function0() { // from class: com.wangzan101.mika.task.ui.RunTraceSectionKt$TraceExportControls$proto$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RunTraceSectionKt$TraceExportControls$proto$1$1$1.invokeSuspend$lambda$0(context, uri);
                }
            }, this);
            if (objSaveTrace == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objSaveTrace;
            mutableIntState = mutableIntState2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableIntState = (MutableIntState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableIntState.setIntValue(((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OutputStream invokeSuspend$lambda$0(Context context, Uri uri) {
        return context.getContentResolver().openOutputStream(uri);
    }
}
