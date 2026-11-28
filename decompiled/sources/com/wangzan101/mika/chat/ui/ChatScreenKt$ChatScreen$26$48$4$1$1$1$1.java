package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.BranchCopyResult;
import com.wangzan101.mika.chat.RetryAttachmentResult;
import com.wangzan101.mika.chat.RetryAttachmentStatus;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$48$4$1$1$1$1", f = "ChatScreen.kt", i = {}, l = {774}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$26$48$4$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Pair<String, String>> $retryFailures$delegate;
    final /* synthetic */ int $turn;
    final /* synthetic */ ChatViewModel $vm;
    int label;

    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RetryAttachmentStatus.values().length];
            try {
                iArr[RetryAttachmentStatus.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RetryAttachmentStatus.OVER_LIMIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$26$48$4$1$1$1$1(ChatViewModel chatViewModel, int i, Context context, MutableState<Pair<String, String>> mutableState, Continuation<? super ChatScreenKt$ChatScreen$26$48$4$1$1$1$1> continuation) {
        super(2, continuation);
        this.$vm = chatViewModel;
        this.$turn = i;
        this.$context = context;
        this.$retryFailures$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$26$48$4$1$1$1$1(this.$vm, this.$turn, this.$context, this.$retryFailures$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$26$48$4$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$vm.branchBefore(this.$turn, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        BranchRetry branchRetry = (BranchRetry) obj;
        if (branchRetry == null) {
            i = R.string.chat_branch_failed;
        } else if (branchRetry.getNeedsReattach()) {
            i = R.string.chat_branch_attachments_readd;
        } else {
            BranchCopyResult value = this.$vm.getBranchCopy().getValue();
            i = (value == null || !value.getTruncated()) ? R.string.chat_branch_done : R.string.chat_branch_attachments_skipped;
        }
        if (branchRetry != null && !branchRetry.getFailures().isEmpty() && Intrinsics.areEqual(this.$vm.getUi().getValue().getConversationId(), branchRetry.getConversationId())) {
            final Context context = this.$context;
            String strJoinToString$default = CollectionsKt.joinToString$default(branchRetry.getFailures(), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$48$4$1$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ChatScreenKt$ChatScreen$26$48$4$1$1$1$1.invokeSuspend$lambda$0(context, (RetryAttachmentResult) obj2);
                }
            }, 30, null);
            if (branchRetry.getScreenNeedsReattach()) {
                str = StringUtils.LF + this.$context.getString(R.string.chat_branch_attachments_readd);
            } else {
                str = "";
            }
            this.$retryFailures$delegate.setValue(TuplesKt.to(branchRetry.getConversationId(), strJoinToString$default + str));
        } else if (branchRetry == null || Intrinsics.areEqual(this.$vm.getUi().getValue().getConversationId(), branchRetry.getConversationId())) {
            Context context2 = this.$context;
            Toast.makeText(context2, context2.getString(i), 0).show();
        }
        this.$vm.clearBranchCopy();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$0(Context context, RetryAttachmentResult retryAttachmentResult) {
        int i;
        int i2 = WhenMappings.$EnumSwitchMapping$0[retryAttachmentResult.getStatus().ordinal()];
        if (i2 == 1) {
            i = R.string.chat_retry_missing;
        } else if (i2 == 2) {
            i = R.string.chat_retry_limit;
        } else {
            i = R.string.chat_retry_failed;
        }
        String string = context.getString(i, StringsKt.substringAfterLast$default(retryAttachmentResult.getPath(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
