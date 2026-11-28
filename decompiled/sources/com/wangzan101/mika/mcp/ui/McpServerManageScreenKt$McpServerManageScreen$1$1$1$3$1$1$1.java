package com.wangzan101.mika.mcp.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.settings.McpServerConfig;
import com.wangzan101.mika.settings.McpServerStore;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: McpServerManageScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$1$1$1", f = "McpServerManageScreen.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
final class McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ McpServerConfig $current;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ McpServerStore $store;
    final /* synthetic */ MutableState<Boolean> $testing$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$1$1$1(McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Continuation<? super McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$1$1$1> continuation) {
        super(2, continuation);
        this.$store = mcpServerStore;
        this.$current = mcpServerConfig;
        this.$testing$delegate = mutableState;
        this.$message$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$1$1$1(this.$store, this.$current, this.$testing$delegate, this.$message$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM8334test0E7RQCE$default;
        String message;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            objM8334test0E7RQCE$default = McpServerStore.m8334test0E7RQCE$default(this.$store, this.$current, null, this, 2, null);
            if (objM8334test0E7RQCE$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM8334test0E7RQCE$default = ((Result) obj).getValue();
        }
        McpServerManageScreenKt.McpServerManageScreen$lambda$16(this.$testing$delegate, false);
        MutableState<String> mutableState = this.$message$delegate;
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM8334test0E7RQCE$default);
        if (thM9752exceptionOrNullimpl == null) {
            message = null;
        } else {
            message = thM9752exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = thM9752exceptionOrNullimpl.getClass().getSimpleName();
            }
        }
        mutableState.setValue(message);
        return Unit.INSTANCE;
    }
}
