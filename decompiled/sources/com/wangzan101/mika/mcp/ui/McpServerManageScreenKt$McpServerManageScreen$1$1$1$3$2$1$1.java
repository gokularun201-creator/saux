package com.wangzan101.mika.mcp.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: McpServerManageScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$2$1$1", f = "McpServerManageScreen.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
final class McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ McpServerConfig $current;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ MutableState<Boolean> $signingIn$delegate;
    final /* synthetic */ McpServerStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$2$1$1(McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, Context context, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Continuation<? super McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$2$1$1> continuation) {
        super(2, continuation);
        this.$store = mcpServerStore;
        this.$current = mcpServerConfig;
        this.$context = context;
        this.$signingIn$delegate = mutableState;
        this.$message$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$2$1$1(this.$store, this.$current, this.$context, this.$signingIn$delegate, this.$message$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM8337authorize0E7RQCE;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            McpServerStore mcpServerStore = this.$store;
            McpServerConfig mcpServerConfig = this.$current;
            final Context context = this.$context;
            this.label = 1;
            objM8337authorize0E7RQCE = mcpServerStore.m8337authorize0E7RQCE(mcpServerConfig, new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$2$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return McpServerManageScreenKt$McpServerManageScreen$1$1$1$3$2$1$1.invokeSuspend$lambda$0(context, (String) obj2);
                }
            }, this);
            if (objM8337authorize0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM8337authorize0E7RQCE = ((Result) obj).getValue();
        }
        McpServerManageScreenKt.McpServerManageScreen$lambda$19(this.$signingIn$delegate, false);
        MutableState<String> mutableState = this.$message$delegate;
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM8337authorize0E7RQCE);
        if (thM9752exceptionOrNullimpl != null) {
            String message = thM9752exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = thM9752exceptionOrNullimpl.getClass().getSimpleName();
            }
            mutableState.setValue(message);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Context context, String str) {
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)).addCategory("android.intent.category.BROWSABLE").addFlags(268435456));
        return Unit.INSTANCE;
    }
}
