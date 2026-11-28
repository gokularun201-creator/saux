package com.wangzan101.mika.ui;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.chat.ConversationStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "id", "", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/chat/ConversationCall;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.MainActivityKt$MikaRoot$voiceCallDeps$1$8", f = "MainActivity.kt", i = {}, l = {551}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$MikaRoot$voiceCallDeps$1$8 extends SuspendLambda implements Function3<String, ConversationCall, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$MikaRoot$voiceCallDeps$1$8(Context context, Continuation<? super MainActivityKt$MikaRoot$voiceCallDeps$1$8> continuation) {
        super(3, continuation);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(String str, ConversationCall conversationCall, Continuation<? super Unit> continuation) {
        MainActivityKt$MikaRoot$voiceCallDeps$1$8 mainActivityKt$MikaRoot$voiceCallDeps$1$8 = new MainActivityKt$MikaRoot$voiceCallDeps$1$8(this.$context, continuation);
        mainActivityKt$MikaRoot$voiceCallDeps$1$8.L$0 = str;
        mainActivityKt$MikaRoot$voiceCallDeps$1$8.L$1 = conversationCall;
        return mainActivityKt$MikaRoot$voiceCallDeps$1$8.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$voiceCallDeps$1$8$1, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.ui.MainActivityKt$MikaRoot$voiceCallDeps$1$8$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ConversationCall $call;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, String str, ConversationCall conversationCall, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$id = str;
            this.$call = conversationCall;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$id, this.$call, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ConversationStore.INSTANCE.shared(this.$context).recordCall(this.$id, this.$call);
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            ConversationCall conversationCall = (ConversationCall) this.L$1;
            this.L$0 = null;
            this.label = 1;
            if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, str, conversationCall, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
